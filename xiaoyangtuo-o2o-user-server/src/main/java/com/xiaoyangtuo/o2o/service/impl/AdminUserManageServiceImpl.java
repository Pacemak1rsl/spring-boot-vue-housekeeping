package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.UserQueryDTO;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.mapper.UserMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminUserManageService;
import com.xiaoyangtuo.o2o.vo.AdminUserVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminUserManageServiceImpl implements AdminUserManageService {

    private final UserMapper userMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminUserManageServiceImpl(UserMapper userMapper,
                                      AdminDataSupport adminDataSupport,
                                      AdminLogService adminLogService) {
        this.userMapper = userMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminUserVO> list(UserQueryDTO dto) {
        List<AdminUserVO> records = userMapper.selectList(new LambdaQueryWrapper<User>().orderByDesc(User::getCreateTime))
                .stream()
                .filter(item -> StringUtils.isBlank(dto.getKeyword())
                        || StringUtils.contains(item.getUsername(), dto.getKeyword())
                        || StringUtils.contains(item.getPhone(), dto.getKeyword()))
                .filter(item -> StringUtils.isBlank(dto.getStatus())
                        || StringUtils.equals(adminDataSupport.toFrontendEnableStatus(item.getStatus()), dto.getStatus()))
                .map(adminDataSupport::toAdminUserListVO)
                .toList();
        return adminDataSupport.paginate(records, dto.getPage(), dto.getSize());
    }

    @Override
    public AdminUserVO detail(Long id) {
        return adminDataSupport.toAdminUserDetailVO(adminDataSupport.requireUser(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        User user = adminDataSupport.requireUser(id);
        user.setStatus(Constants.USER_STATUS_NORMAL);
        userMapper.updateById(user);
        adminLogService.record("用户管理", "启用", "启用用户: " + user.getUsername(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disable(Long id) {
        User user = adminDataSupport.requireUser(id);
        user.setStatus(Constants.USER_STATUS_DISABLED);
        userMapper.updateById(user);
        adminLogService.record("用户管理", "禁用", "禁用用户: " + user.getUsername(), Constants.LOG_RESULT_SUCCESS);
    }
}
