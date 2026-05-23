package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.AdminLoginDTO;
import com.xiaoyangtuo.o2o.entity.AdminUser;
import com.xiaoyangtuo.o2o.entity.OperationLog;
import com.xiaoyangtuo.o2o.mapper.AdminUserMapper;
import com.xiaoyangtuo.o2o.mapper.OperationLogMapper;
import com.xiaoyangtuo.o2o.security.AuthUser;
import com.xiaoyangtuo.o2o.security.JwtUtil;
import com.xiaoyangtuo.o2o.service.AdminAuthService;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import com.xiaoyangtuo.o2o.vo.AdminLoginVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AdminAuthServiceImpl implements AdminAuthService {

    private final AdminUserMapper adminUserMapper;
    private final OperationLogMapper operationLogMapper;
    private final AdminDataSupport adminDataSupport;
    private final JwtUtil jwtUtil;

    public AdminAuthServiceImpl(AdminUserMapper adminUserMapper,
                                OperationLogMapper operationLogMapper,
                                AdminDataSupport adminDataSupport,
                                JwtUtil jwtUtil) {
        this.adminUserMapper = adminUserMapper;
        this.operationLogMapper = operationLogMapper;
        this.adminDataSupport = adminDataSupport;
        this.jwtUtil = jwtUtil;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminLoginVO login(AdminLoginDTO dto) {
        AdminUser admin = adminUserMapper.selectOne(new LambdaQueryWrapper<AdminUser>()
                .eq(AdminUser::getUsername, dto.getUsername())
                .last("limit 1"));
        if (admin == null) {
            throw new BusinessException("Admin account not found");
        }
        if (!PasswordUtil.matches(dto.getPassword(), admin.getPassword())) {
            throw new BusinessException("Invalid username or password");
        }
        if (!Constants.ADMIN_STATUS_NORMAL.equals(admin.getStatus())) {
            throw new BusinessException("Admin account is disabled");
        }

        admin.setLastLoginTime(LocalDateTime.now());
        adminUserMapper.updateById(admin);

        AuthUser authUser = AuthUser.builder()
                .userId(admin.getId())
                .username(admin.getUsername())
                .role(Constants.ROLE_ADMIN)
                .build();

        AdminLoginVO vo = new AdminLoginVO();
        vo.setToken(jwtUtil.generateToken(authUser));
        vo.setRole(Constants.ROLE_ADMIN);
        vo.setAdminInfo(adminDataSupport.toAdminProfileVO(admin));

        OperationLog log = new OperationLog();
        log.setOperatorId(admin.getId());
        log.setOperatorRole(Constants.ROLE_ADMIN);
        log.setOperatorName(admin.getNickname() == null ? admin.getUsername() : admin.getNickname());
        log.setModule("管理员认证");
        log.setOperation("登录");
        log.setContent("管理员登录后台");
        log.setIp("127.0.0.1");
        log.setResult(Constants.LOG_RESULT_SUCCESS);
        log.setCreateTime(LocalDateTime.now());
        operationLogMapper.insert(log);

        return vo;
    }

    @Override
    public void logout() {
        // Frontend clears token. Keep backend stateless for now.
    }
}
