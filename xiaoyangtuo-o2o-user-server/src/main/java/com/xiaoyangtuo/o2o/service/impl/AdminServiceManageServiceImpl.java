package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.ServiceAuditDTO;
import com.xiaoyangtuo.o2o.dto.ServiceQueryDTO;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminServiceManageService;
import com.xiaoyangtuo.o2o.vo.AdminServiceVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminServiceManageServiceImpl implements AdminServiceManageService {

    private final ServiceItemMapper serviceItemMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminServiceManageServiceImpl(ServiceItemMapper serviceItemMapper,
                                         AdminDataSupport adminDataSupport,
                                         AdminLogService adminLogService) {
        this.serviceItemMapper = serviceItemMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminServiceVO> list(ServiceQueryDTO dto) {
        List<AdminServiceVO> records = serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                        .orderByDesc(ServiceItem::getUpdateTime))
                .stream()
                .filter(item -> StringUtils.isBlank(dto.getKeyword()) || StringUtils.contains(item.getName(), dto.getKeyword()))
                .filter(item -> dto.getCategoryId() == null || dto.getCategoryId().equals(item.getCategoryId()))
                .filter(item -> StringUtils.isBlank(dto.getCategoryType()) || StringUtils.equals(item.getCategoryType(), dto.getCategoryType()))
                .filter(item -> dto.getMerchantId() == null || dto.getMerchantId().equals(item.getMerchantId()))
                .filter(item -> StringUtils.isBlank(dto.getReviewStatus()) || StringUtils.equals(item.getReviewStatus(), dto.getReviewStatus()))
                .filter(item -> StringUtils.isBlank(dto.getSaleStatus()) || StringUtils.equals(item.getSaleStatus(), dto.getSaleStatus()))
                .filter(item -> StringUtils.isBlank(dto.getStatus()) || StringUtils.equals(adminDataSupport.serviceViewStatus(item), dto.getStatus()))
                .map(adminDataSupport::toServiceVO)
                .toList();
        return adminDataSupport.paginate(records, dto.getPage(), dto.getSize());
    }

    @Override
    public AdminServiceVO detail(Long id) {
        return adminDataSupport.toServiceVO(adminDataSupport.requireService(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void offline(Long id, ServiceAuditDTO dto) {
        ServiceItem service = adminDataSupport.requireService(id);
        service.setSaleStatus(Constants.SERVICE_SALE_OFFLINE);
        if (dto != null && StringUtils.isNotBlank(dto.getReason())) {
            service.setRejectReason(dto.getReason().trim());
        }
        serviceItemMapper.updateById(service);
        adminLogService.record("服务管理", "强制下架", "强制下架服务: " + service.getName(), Constants.LOG_RESULT_SUCCESS);
    }
}
