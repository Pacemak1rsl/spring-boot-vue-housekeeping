package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.CouponDTO;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.service.AdminCouponManageService;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.vo.AdminCouponVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminCouponManageServiceImpl implements AdminCouponManageService {

    private final CouponMapper couponMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminCouponManageServiceImpl(CouponMapper couponMapper,
                                         AdminDataSupport adminDataSupport,
                                         AdminLogService adminLogService) {
        this.couponMapper = couponMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminCouponVO> list(String keyword, String creatorType, String status, long page, long size) {
        List<AdminCouponVO> records = couponMapper.selectList(new LambdaQueryWrapper<Coupon>()
                        .orderByDesc(Coupon::getCreateTime))
                .stream()
                .filter(item -> StringUtils.isBlank(keyword) || StringUtils.contains(item.getName(), keyword))
                .filter(item -> StringUtils.isBlank(creatorType) || StringUtils.equals(item.getCreatorType(), creatorType))
                .filter(item -> StringUtils.isBlank(status) || StringUtils.equals(item.getStatus(), adminDataSupport.couponStatusDb(status)))
                .map(adminDataSupport::toCouponVO)
                .toList();
        return adminDataSupport.paginate(records, page, size);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminCouponVO create(CouponDTO dto) {
        if (dto.getAmount() == null || dto.getAmount().compareTo(java.math.BigDecimal.ZERO) <= 0) {
            throw new BusinessException("优惠券金额必须大于0");
        }
        if (dto.getEndTime() != null && dto.getStartTime() != null && dto.getEndTime().isBefore(dto.getStartTime())) {
            throw new BusinessException("优惠券结束时间不能早于开始时间");
        }
        Coupon entity = new Coupon();
        entity.setCreatorType(Constants.COUPON_CREATOR_PLATFORM);
        entity.setName(dto.getName());
        entity.setAmount(dto.getAmount());
        entity.setConditionAmount(dto.getConditionAmount() != null ? dto.getConditionAmount() : dto.getCondition());
        entity.setApplyCategory(dto.getApplyCategory());
        entity.setApplyServiceIds(dto.getApplyServiceIds());
        entity.setStartTime(dto.getStartTime());
        entity.setEndTime(dto.getEndTime());
        entity.setTotalCount(dto.getTotalCount() != null ? dto.getTotalCount() : 0);
        entity.setReceivedCount(0);
        entity.setUsedCount(0);
        entity.setStatus(Constants.COUPON_ENABLED);
        entity.setInstruction(dto.getInstruction());
        couponMapper.insert(entity);
        adminLogService.record("优惠券管理", "新增", "新增平台优惠券: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toCouponVO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminCouponVO update(Long id, CouponDTO dto) {
        Coupon entity = adminDataSupport.requireCoupon(id);
        if (dto.getEndTime() != null && dto.getStartTime() != null && dto.getEndTime().isBefore(dto.getStartTime())) {
            throw new BusinessException("优惠券结束时间不能早于开始时间");
        }
        entity.setName(dto.getName());
        if (dto.getAmount() != null) {
            entity.setAmount(dto.getAmount());
        }
        if (dto.getConditionAmount() != null) {
            entity.setConditionAmount(dto.getConditionAmount());
        } else if (dto.getCondition() != null) {
            entity.setConditionAmount(dto.getCondition());
        }
        entity.setApplyCategory(dto.getApplyCategory());
        entity.setApplyServiceIds(dto.getApplyServiceIds());
        entity.setStartTime(dto.getStartTime());
        entity.setEndTime(dto.getEndTime());
        if (dto.getTotalCount() != null) {
            entity.setTotalCount(dto.getTotalCount());
        }
        if (StringUtils.isNotBlank(dto.getStatus())) {
            entity.setStatus(adminDataSupport.couponStatusDb(dto.getStatus()));
        }
        entity.setInstruction(dto.getInstruction());
        couponMapper.updateById(entity);
        adminLogService.record("优惠券管理", "编辑", "编辑优惠券: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toCouponVO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        Coupon entity = adminDataSupport.requireCoupon(id);
        entity.setStatus(Constants.COUPON_ENABLED);
        couponMapper.updateById(entity);
        adminLogService.record("优惠券管理", "启用", "启用优惠券: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disable(Long id) {
        Coupon entity = adminDataSupport.requireCoupon(id);
        entity.setStatus(Constants.COUPON_DISABLED);
        couponMapper.updateById(entity);
        adminLogService.record("优惠券管理", "停用", "停用优惠券: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        Coupon entity = adminDataSupport.requireCoupon(id);
        couponMapper.deleteById(id);
        adminLogService.record("优惠券管理", "删除", "删除优惠券: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
    }
}
