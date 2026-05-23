package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.ServiceAuditDTO;
import com.xiaoyangtuo.o2o.dto.ServiceQueryDTO;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminServiceAuditService;
import com.xiaoyangtuo.o2o.vo.AdminServiceVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminServiceAuditServiceImpl implements AdminServiceAuditService {

    private final ServiceItemMapper serviceItemMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminServiceAuditServiceImpl(ServiceItemMapper serviceItemMapper,
                                        AdminDataSupport adminDataSupport,
                                        AdminLogService adminLogService) {
        this.serviceItemMapper = serviceItemMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminServiceVO> list(ServiceQueryDTO dto) {
        List<AdminServiceVO> records = serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                        .eq(ServiceItem::getReviewStatus, Constants.SERVICE_REVIEW_PENDING)
                        .orderByDesc(ServiceItem::getUpdateTime))
                .stream()
                .filter(item -> StringUtils.isBlank(dto.getKeyword()) || StringUtils.contains(item.getName(), dto.getKeyword()))
                .filter(item -> dto.getCategoryId() == null || dto.getCategoryId().equals(item.getCategoryId()))
                .filter(item -> StringUtils.isBlank(dto.getCategoryType()) || StringUtils.equals(item.getCategoryType(), dto.getCategoryType()))
                .filter(item -> dto.getMerchantId() == null || dto.getMerchantId().equals(item.getMerchantId()))
                .map(adminDataSupport::toServiceVO)
                .toList();
        return adminDataSupport.paginate(records, dto.getPage(), dto.getSize());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approve(Long id) {
        ServiceItem service = adminDataSupport.requireService(id);
        if (!Constants.SERVICE_REVIEW_PENDING.equals(service.getReviewStatus())) {
            throw new BusinessException("Only pending services can be approved");
        }
        service.setReviewStatus(Constants.SERVICE_REVIEW_APPROVED);
        service.setSaleStatus(Constants.SERVICE_SALE_ONLINE);
        service.setRejectReason(null);
        serviceItemMapper.updateById(service);
        adminLogService.record("服务审核", "通过", "审核通过服务: " + service.getName(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void reject(Long id, ServiceAuditDTO dto) {
        ServiceItem service = adminDataSupport.requireService(id);
        if (!Constants.SERVICE_REVIEW_PENDING.equals(service.getReviewStatus())) {
            throw new BusinessException("Only pending services can be rejected");
        }
        if (StringUtils.isBlank(dto.getRejectReason())) {
            throw new BusinessException("Reject reason is required");
        }
        service.setReviewStatus(Constants.SERVICE_REVIEW_REJECTED);
        service.setSaleStatus(Constants.SERVICE_SALE_OFFLINE);
        service.setRejectReason(dto.getRejectReason().trim());
        serviceItemMapper.updateById(service);
        adminLogService.record("服务审核", "驳回", "驳回服务: " + service.getName(), Constants.LOG_RESULT_SUCCESS);
    }
}
