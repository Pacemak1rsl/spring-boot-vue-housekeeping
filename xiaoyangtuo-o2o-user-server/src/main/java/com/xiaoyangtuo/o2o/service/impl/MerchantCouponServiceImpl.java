package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.MerchantCouponDTO;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.service.MerchantCouponService;
import com.xiaoyangtuo.o2o.vo.MerchantCouponVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class MerchantCouponServiceImpl implements MerchantCouponService {

    private final CouponMapper couponMapper;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantCouponServiceImpl(CouponMapper couponMapper, MerchantDataSupport merchantDataSupport) {
        this.couponMapper = couponMapper;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    public List<MerchantCouponVO> list(String status, long page, long size) {
        Long merchantId = merchantDataSupport.currentMerchantId();
        List<MerchantCouponVO> result = couponMapper.selectList(new LambdaQueryWrapper<Coupon>()
                        .eq(Coupon::getCreatorType, Constants.COUPON_CREATOR_MERCHANT)
                        .eq(Coupon::getCreatorId, merchantId))
                .stream()
                .peek(this::refreshExpiredStatus)
                .filter(item -> StringUtils.isBlank(status)
                        || StringUtils.equals(merchantDataSupport.toFrontendSwitchStatus(item.getStatus()), status))
                .sorted(Comparator.comparing(Coupon::getUpdateTime, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .map(merchantDataSupport::toMerchantCouponVO)
                .toList();
        return paginate(result, page, size);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantCouponVO create(MerchantCouponDTO dto) {
        validateCoupon(dto);
        Merchant merchant = merchantDataSupport.requireCurrentMerchant();
        merchantDataSupport.ensureMerchantCanOperate(merchant);

        Coupon coupon = new Coupon();
        coupon.setCreatorType(Constants.COUPON_CREATOR_MERCHANT);
        coupon.setCreatorId(merchant.getId());
        fillCouponFields(coupon, dto, merchant.getId());
        coupon.setReceivedCount(0);
        coupon.setUsedCount(0);
        coupon.setStatus(resolveInitialStatus(dto.getEndTime()));
        couponMapper.insert(coupon);
        return merchantDataSupport.toMerchantCouponVO(coupon);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantCouponVO update(Long id, MerchantCouponDTO dto) {
        validateCoupon(dto);
        Coupon coupon = merchantDataSupport.requireCouponOwned(merchantDataSupport.currentMerchantId(), id);
        fillCouponFields(coupon, dto, coupon.getCreatorId());
        if (coupon.getEndTime() != null && coupon.getEndTime().isBefore(LocalDateTime.now())) {
            coupon.setStatus(Constants.COUPON_STATUS_EXPIRED);
        }
        couponMapper.updateById(coupon);
        return merchantDataSupport.toMerchantCouponVO(coupon);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantCouponVO enable(Long id) {
        Coupon coupon = merchantDataSupport.requireCouponOwned(merchantDataSupport.currentMerchantId(), id);
        coupon.setStatus(resolveInitialStatus(coupon.getEndTime()));
        couponMapper.updateById(coupon);
        return merchantDataSupport.toMerchantCouponVO(coupon);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantCouponVO disable(Long id) {
        Coupon coupon = merchantDataSupport.requireCouponOwned(merchantDataSupport.currentMerchantId(), id);
        coupon.setStatus(Constants.COUPON_STATUS_DISABLED);
        couponMapper.updateById(coupon);
        return merchantDataSupport.toMerchantCouponVO(coupon);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        Coupon coupon = merchantDataSupport.requireCouponOwned(merchantDataSupport.currentMerchantId(), id);
        couponMapper.deleteById(coupon.getId());
    }

    private void fillCouponFields(Coupon coupon, MerchantCouponDTO dto, Long merchantId) {
        coupon.setName(StringUtils.trimToEmpty(dto.getName()));
        coupon.setAmount(dto.getAmount());
        coupon.setConditionAmount(dto.getCondition() != null ? dto.getCondition() : dto.getConditionAmount());
        coupon.setApplyCategory(StringUtils.defaultIfBlank(dto.getApplyCategory(), "all"));
        coupon.setApplyServiceIds(resolveApplyServiceIds(dto, merchantId));
        coupon.setStartTime(dto.getStartTime());
        coupon.setEndTime(dto.getEndTime());
        coupon.setTotalCount(dto.getTotalCount() == null ? 0 : dto.getTotalCount());
        coupon.setInstruction(dto.getInstruction());
    }

    private String resolveApplyServiceIds(MerchantCouponDTO dto, Long merchantId) {
        if (dto.getApplyServices() != null && !dto.getApplyServices().isEmpty()) {
            return merchantDataSupport.resolveServiceIds(dto.getApplyServices(), merchantId);
        }
        return StringUtils.trimToNull(dto.getApplyServiceIds());
    }

    private void validateCoupon(MerchantCouponDTO dto) {
        if (dto.getAmount() == null || dto.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("优惠券金额必须大于 0");
        }
        if (dto.getStartTime() == null || dto.getEndTime() == null) {
            throw new BusinessException("优惠券开始时间和结束时间不能为空");
        }
        if (dto.getEndTime().isBefore(dto.getStartTime())) {
            throw new BusinessException("优惠券结束时间不能早于开始时间");
        }
    }

    private void refreshExpiredStatus(Coupon coupon) {
        if (coupon.getEndTime() != null
                && coupon.getEndTime().isBefore(LocalDateTime.now())
                && !Constants.COUPON_STATUS_EXPIRED.equals(coupon.getStatus())) {
            coupon.setStatus(Constants.COUPON_STATUS_EXPIRED);
            couponMapper.updateById(coupon);
        }
    }

    private String resolveInitialStatus(LocalDateTime endTime) {
        return endTime != null && endTime.isBefore(LocalDateTime.now())
                ? Constants.COUPON_STATUS_EXPIRED
                : Constants.COUPON_STATUS_ENABLED;
    }

    private <T> List<T> paginate(List<T> source, long page, long size) {
        if (source.isEmpty()) {
            return Collections.emptyList();
        }
        long safePage = Math.max(page, 1);
        long safeSize = size <= 0 ? source.size() : size;
        int from = (int) Math.min((safePage - 1) * safeSize, source.size());
        int to = (int) Math.min(from + safeSize, source.size());
        if (from >= to) {
            return Collections.emptyList();
        }
        return source.subList(from, to);
    }
}
