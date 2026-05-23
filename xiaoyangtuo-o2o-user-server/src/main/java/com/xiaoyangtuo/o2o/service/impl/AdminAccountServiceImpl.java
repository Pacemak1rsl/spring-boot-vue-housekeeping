package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.AdminAccountDTO;
import com.xiaoyangtuo.o2o.entity.AdminUser;
import com.xiaoyangtuo.o2o.mapper.AdminUserMapper;
import com.xiaoyangtuo.o2o.service.AdminAccountService;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import com.xiaoyangtuo.o2o.vo.AdminAccountVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminAccountServiceImpl implements AdminAccountService {

    private final AdminUserMapper adminUserMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminAccountServiceImpl(AdminUserMapper adminUserMapper,
                                   AdminDataSupport adminDataSupport,
                                   AdminLogService adminLogService) {
        this.adminUserMapper = adminUserMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public List<AdminAccountVO> list() {
        return adminUserMapper.selectList(new LambdaQueryWrapper<AdminUser>().orderByDesc(AdminUser::getCreateTime))
                .stream()
                .map(adminDataSupport::toAdminAccountVO)
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminAccountVO create(AdminAccountDTO dto) {
        long exists = adminUserMapper.selectCount(new LambdaQueryWrapper<AdminUser>()
                .eq(AdminUser::getUsername, dto.getUsername()));
        if (exists > 0) {
            throw new BusinessException("Admin username already exists");
        }
        AdminUser admin = new AdminUser();
        admin.setUsername(dto.getUsername());
        admin.setPassword(PasswordUtil.encode(StringUtils.defaultIfBlank(dto.getPassword(), "123456")));
        admin.setNickname(StringUtils.defaultIfBlank(dto.getNickname(), dto.getUsername()));
        admin.setAvatar(dto.getAvatar());
        admin.setPhone(dto.getPhone());
        admin.setStatus(StringUtils.defaultIfBlank(dto.getStatus(), Constants.ADMIN_STATUS_NORMAL));
        adminUserMapper.insert(admin);
        adminLogService.record("管理员账号", "新增", "新增管理员账号: " + admin.getUsername(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toAdminAccountVO(admin);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminAccountVO update(Long id, AdminAccountDTO dto) {
        AdminUser admin = adminDataSupport.requireAdmin(id);
        if (StringUtils.isNotBlank(dto.getNickname())) {
            admin.setNickname(dto.getNickname().trim());
        }
        if (StringUtils.isNotBlank(dto.getAvatar())) {
            admin.setAvatar(dto.getAvatar().trim());
        }
        if (StringUtils.isNotBlank(dto.getPhone())) {
            admin.setPhone(dto.getPhone().trim());
        }
        if (StringUtils.isNotBlank(dto.getStatus())) {
            admin.setStatus("enabled".equals(dto.getStatus()) ? Constants.ADMIN_STATUS_NORMAL : dto.getStatus());
        }
        adminUserMapper.updateById(admin);
        adminLogService.record("管理员账号", "编辑", "编辑管理员账号: " + admin.getUsername(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toAdminAccountVO(admin);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        AdminUser admin = adminDataSupport.requireAdmin(id);
        admin.setStatus(Constants.ADMIN_STATUS_NORMAL);
        adminUserMapper.updateById(admin);
        adminLogService.record("管理员账号", "启用", "启用管理员账号: " + admin.getUsername(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disable(Long id) {
        if (adminDataSupport.currentAdminId().equals(id)) {
            throw new BusinessException("Current admin cannot be disabled");
        }
        AdminUser admin = adminDataSupport.requireAdmin(id);
        admin.setStatus(Constants.ADMIN_STATUS_DISABLED);
        adminUserMapper.updateById(admin);
        adminLogService.record("管理员账号", "禁用", "禁用管理员账号: " + admin.getUsername(), Constants.LOG_RESULT_SUCCESS);
    }
}
