package com.xiaoyangtuo.o2o.service.impl;

import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.AdminPasswordUpdateDTO;
import com.xiaoyangtuo.o2o.dto.AdminProfileUpdateDTO;
import com.xiaoyangtuo.o2o.entity.AdminUser;
import com.xiaoyangtuo.o2o.mapper.AdminUserMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminProfileService;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import com.xiaoyangtuo.o2o.vo.AdminProfileVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminProfileServiceImpl implements AdminProfileService {

    private final AdminUserMapper adminUserMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminProfileServiceImpl(AdminUserMapper adminUserMapper,
                                   AdminDataSupport adminDataSupport,
                                   AdminLogService adminLogService) {
        this.adminUserMapper = adminUserMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public AdminProfileVO profile() {
        return adminDataSupport.toAdminProfileVO(adminDataSupport.currentAdmin());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminProfileVO update(AdminProfileUpdateDTO dto) {
        AdminUser admin = adminDataSupport.currentAdmin();
        if (StringUtils.isNotBlank(dto.getNickname())) {
            admin.setNickname(dto.getNickname().trim());
        }
        if (StringUtils.isNotBlank(dto.getAvatar())) {
            admin.setAvatar(dto.getAvatar().trim());
        }
        if (StringUtils.isNotBlank(dto.getPhone())) {
            admin.setPhone(dto.getPhone().trim());
        }
        adminUserMapper.updateById(admin);
        adminLogService.record("管理员信息", "更新资料", "更新管理员个人资料", Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toAdminProfileVO(admin);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePassword(AdminPasswordUpdateDTO dto) {
        AdminUser admin = adminDataSupport.currentAdmin();
        if (!PasswordUtil.matches(dto.getOldPassword(), admin.getPassword())) {
            throw new BusinessException("Old password is incorrect");
        }
        admin.setPassword(PasswordUtil.encode(dto.getNewPassword()));
        adminUserMapper.updateById(admin);
        adminLogService.record("管理员信息", "修改密码", "修改管理员登录密码", Constants.LOG_RESULT_SUCCESS);
    }
}
