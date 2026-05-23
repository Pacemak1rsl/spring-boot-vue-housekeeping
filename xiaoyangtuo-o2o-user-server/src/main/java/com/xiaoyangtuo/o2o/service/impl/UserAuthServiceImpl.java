package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.UserLoginDTO;
import com.xiaoyangtuo.o2o.dto.UserRegisterDTO;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.mapper.UserMapper;
import com.xiaoyangtuo.o2o.security.AuthUser;
import com.xiaoyangtuo.o2o.security.JwtUtil;
import com.xiaoyangtuo.o2o.service.SmsService;
import com.xiaoyangtuo.o2o.service.UserAuthService;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import com.xiaoyangtuo.o2o.vo.LoginVO;
import com.xiaoyangtuo.o2o.vo.UserProfileVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

@Service
public class UserAuthServiceImpl implements UserAuthService {

    private static final Pattern PHONE_PATTERN = Pattern.compile("^1\\d{10}$");

    private final UserMapper userMapper;
    private final SmsService smsService;
    private final JwtUtil jwtUtil;
    private final UserDataSupport userDataSupport;

    public UserAuthServiceImpl(UserMapper userMapper, SmsService smsService, JwtUtil jwtUtil, UserDataSupport userDataSupport) {
        this.userMapper = userMapper;
        this.smsService = smsService;
        this.jwtUtil = jwtUtil;
        this.userDataSupport = userDataSupport;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void register(UserRegisterDTO dto) {
        validatePhone(dto.getPhone());
        smsService.validateCode(dto.getPhone(), Constants.SMS_SCENE_REGISTER, dto.getSmsCode());

        User exists = userMapper.selectOne(new LambdaQueryWrapper<User>()
                .eq(User::getPhone, dto.getPhone())
                .last("limit 1"));
        if (exists != null) {
            throw new BusinessException("该手机号已注册");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPhone(dto.getPhone());
        user.setPassword(PasswordUtil.encode(dto.getPassword()));
        user.setStatus(Constants.USER_STATUS_NORMAL);
        user.setDeleted(0);
        userMapper.insert(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public LoginVO login(UserLoginDTO dto) {
        String loginType = StringUtils.trimToEmpty(dto.getLoginType());
        String identifier = StringUtils.trimToEmpty(dto.getPhone());

        User user;
        if ("password".equals(loginType)) {
            user = findByPhoneOrUsername(identifier);
            if (user == null || user.getDeleted() == 1) {
                throw new BusinessException("账号或密码错误");
            }
            if (!verifyAndUpgradePassword(user, dto.getPassword())) {
                throw new BusinessException("账号或密码错误");
            }
        } else if ("sms".equals(loginType)) {
            validatePhone(identifier);
            smsService.validateCode(identifier, Constants.SMS_SCENE_LOGIN, dto.getSmsCode());
            user = userMapper.selectOne(new LambdaQueryWrapper<User>()
                    .eq(User::getPhone, identifier)
                    .last("limit 1"));
            if (user == null || user.getDeleted() == 1) {
                throw new BusinessException("该手机号未注册");
            }
        } else {
            throw new BusinessException("不支持的登录方式");
        }

        if (!Constants.USER_STATUS_NORMAL.equals(user.getStatus())) {
            throw new BusinessException("当前账号已被禁用");
        }

        user.setLastLoginTime(LocalDateTime.now());
        userMapper.updateById(user);

        String token = jwtUtil.generateToken(AuthUser.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .phone(user.getPhone())
                .role(Constants.ROLE_USER)
                .build());

        LoginVO vo = new LoginVO();
        vo.setToken(token);
        vo.setRole(Constants.ROLE_USER);
        vo.setUserInfo(userDataSupport.toUserProfile(user));
        return vo;
    }

    @Override
    public void logout() {
        // 当前为 JWT 无状态登录，前端删除 token 即可。
    }

    @Override
    public Map<String, Object> getSession() {
        User user = userDataSupport.requireCurrentUser();
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("token", null);
        result.put("user", userDataSupport.toUserProfile(user));
        return result;
    }

    @Override
    public UserProfileVO getCurrentProfile() {
        return userDataSupport.toUserProfile(userDataSupport.requireCurrentUser());
    }

    private void validatePhone(String phone) {
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            throw new BusinessException("手机号格式不正确");
        }
    }

    private User findByPhoneOrUsername(String identifier) {
        if (StringUtils.isBlank(identifier)) {
            throw new BusinessException("账号不能为空");
        }
        return userMapper.selectOne(new LambdaQueryWrapper<User>()
                .and(wrapper -> wrapper.eq(User::getPhone, identifier).or().eq(User::getUsername, identifier))
                .last("limit 1"));
    }

    /**
     * 兼容初始化 SQL 中的明文密码，并在首次成功登录时自动升级为 BCrypt。
     */
    private boolean verifyAndUpgradePassword(User user, String rawPassword) {
        if (StringUtils.isBlank(rawPassword) || StringUtils.isBlank(user.getPassword())) {
            return false;
        }
        if (user.getPassword().startsWith("$2")) {
            return PasswordUtil.matches(rawPassword, user.getPassword());
        }
        if (!StringUtils.equals(rawPassword, user.getPassword())) {
            return false;
        }
        user.setPassword(PasswordUtil.encode(rawPassword));
        return true;
    }
}
