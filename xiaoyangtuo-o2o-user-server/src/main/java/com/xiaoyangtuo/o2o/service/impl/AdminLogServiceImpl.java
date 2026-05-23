package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.entity.AdminUser;
import com.xiaoyangtuo.o2o.entity.OperationLog;
import com.xiaoyangtuo.o2o.mapper.OperationLogMapper;
import com.xiaoyangtuo.o2o.security.LoginUserContext;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.vo.AdminLogVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdminLogServiceImpl implements AdminLogService {

    private final OperationLogMapper operationLogMapper;
    private final AdminDataSupport adminDataSupport;

    public AdminLogServiceImpl(OperationLogMapper operationLogMapper, AdminDataSupport adminDataSupport) {
        this.operationLogMapper = operationLogMapper;
        this.adminDataSupport = adminDataSupport;
    }

    @Override
    public PageResult<AdminLogVO> list(String operatorName,
                                       String module,
                                       String operation,
                                       LocalDate startDate,
                                       LocalDate endDate,
                                       long page,
                                       long size) {
        List<AdminLogVO> logs = operationLogMapper.selectList(new LambdaQueryWrapper<OperationLog>()
                        .orderByDesc(OperationLog::getCreateTime))
                .stream()
                .filter(item -> StringUtils.isBlank(operatorName) || StringUtils.contains(item.getOperatorName(), operatorName))
                .filter(item -> StringUtils.isBlank(module) || StringUtils.equals(item.getModule(), module))
                .filter(item -> StringUtils.isBlank(operation) || StringUtils.contains(item.getOperation(), operation))
                .filter(item -> adminDataSupport.inDateRange(item.getCreateTime(), startDate, endDate))
                .map(adminDataSupport::toLogVO)
                .toList();
        return adminDataSupport.paginate(logs, page, size);
    }

    @Override
    public void record(String module, String operation, String content, String result) {
        OperationLog log = new OperationLog();
        if (LoginUserContext.getUserId() != null) {
            AdminUser admin = adminDataSupport.currentAdmin();
            log.setOperatorId(admin.getId());
            log.setOperatorRole(Constants.ROLE_ADMIN);
            log.setOperatorName(admin.getNickname() == null ? admin.getUsername() : admin.getNickname());
        } else {
            log.setOperatorRole(Constants.ROLE_ADMIN);
            log.setOperatorName("system");
        }
        log.setModule(module);
        log.setOperation(operation);
        log.setContent(content);
        log.setIp("127.0.0.1");
        log.setResult(StringUtils.defaultIfBlank(result, Constants.LOG_RESULT_SUCCESS));
        log.setCreateTime(LocalDateTime.now());
        operationLogMapper.insert(log);
    }
}
