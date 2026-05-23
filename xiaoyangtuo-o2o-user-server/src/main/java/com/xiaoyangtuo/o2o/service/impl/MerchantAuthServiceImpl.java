package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.MerchantLoginDTO;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.security.AuthUser;
import com.xiaoyangtuo.o2o.security.JwtUtil;
import com.xiaoyangtuo.o2o.service.MerchantAuthService;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import com.xiaoyangtuo.o2o.vo.MerchantLoginVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class MerchantAuthServiceImpl implements MerchantAuthService {

    private final MerchantMapper merchantMapper;
    private final JwtUtil jwtUtil;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantAuthServiceImpl(MerchantMapper merchantMapper, JwtUtil jwtUtil, MerchantDataSupport merchantDataSupport) {
        this.merchantMapper = merchantMapper;
        this.jwtUtil = jwtUtil;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantLoginVO login(MerchantLoginDTO dto) {
        Merchant merchant = merchantMapper.selectOne(new LambdaQueryWrapper<Merchant>()
                .eq(Merchant::getAccount, StringUtils.trimToEmpty(dto.getAccount()))
                .last("limit 1"));
        if (merchant == null) {
            throw new BusinessException("商家账号不存在");
        }
        if (!verifyAndUpgradePassword(merchant, dto.getPassword())) {
            throw new BusinessException("账号或密码错误");
        }
        merchantDataSupport.ensureMerchantCanLogin(merchant);
        merchant.setLastLoginTime(LocalDateTime.now());
        merchantMapper.updateById(merchant);

        MerchantLoginVO vo = new MerchantLoginVO();
        vo.setToken(jwtUtil.generateToken(AuthUser.builder()
                .userId(merchant.getId())
                .username(merchant.getAccount())
                .phone(merchant.getPhone())
                .role(Constants.ROLE_MERCHANT)
                .build()));
        vo.setRole(Constants.ROLE_MERCHANT);
        vo.setMerchantInfo(merchantDataSupport.toMerchantProfileVO(merchant));
        return vo;
    }

    @Override
    public void logout() {
        // 当前使用 JWT 无状态登录，前端清理 token 即可。
    }

    private boolean verifyAndUpgradePassword(Merchant merchant, String rawPassword) {
        if (StringUtils.isBlank(rawPassword) || StringUtils.isBlank(merchant.getPassword())) {
            return false;
        }
        if (merchant.getPassword().startsWith("$2")) {
            return PasswordUtil.matches(rawPassword, merchant.getPassword());
        }
        if (!StringUtils.equals(rawPassword, merchant.getPassword())) {
            return false;
        }
        merchant.setPassword(PasswordUtil.encode(rawPassword));
        merchantMapper.updateById(merchant);
        return true;
    }
}
