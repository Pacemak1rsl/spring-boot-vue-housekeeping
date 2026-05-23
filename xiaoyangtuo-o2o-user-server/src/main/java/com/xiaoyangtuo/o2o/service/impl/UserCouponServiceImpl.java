package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.UserCoupon;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.mapper.UserCouponMapper;
import com.xiaoyangtuo.o2o.service.UserCouponService;
import com.xiaoyangtuo.o2o.vo.CouponVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class UserCouponServiceImpl implements UserCouponService {

    private final CouponMapper couponMapper;
    private final UserCouponMapper userCouponMapper;
    private final UserDataSupport userDataSupport;

    public UserCouponServiceImpl(CouponMapper couponMapper, UserCouponMapper userCouponMapper, UserDataSupport userDataSupport) {
        this.couponMapper = couponMapper;
        this.userCouponMapper = userCouponMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    public List<CouponVO> listUserCoupons(String status) {
        Long userId = userDataSupport.currentUserId();
        return userCouponMapper.selectList(new LambdaQueryWrapper<UserCoupon>()
                        .eq(UserCoupon::getUserId, userId)
                        .orderByDesc(UserCoupon::getReceiveTime))
                .stream()
                .map(userCoupon -> {
                    Coupon coupon = couponMapper.selectById(userCoupon.getCouponId());
                    return coupon == null ? null : userDataSupport.toCouponVO(coupon, userCoupon);
                })
                .filter(java.util.Objects::nonNull)
                .filter(item -> status == null || "all".equals(status) || status.equals(item.getStatus()))
                .toList();
    }

    @Override
    public List<CouponVO> listAvailableCoupons() {
        Long userId = userDataSupport.currentUserId();
        List<Long> receivedCouponIds = userCouponMapper.selectList(new LambdaQueryWrapper<UserCoupon>()
                        .eq(UserCoupon::getUserId, userId))
                .stream()
                .map(UserCoupon::getCouponId)
                .toList();

        return couponMapper.selectList(new LambdaQueryWrapper<Coupon>()
                        .eq(Coupon::getStatus, "enabled")
                        .ge(Coupon::getEndTime, LocalDateTime.now()))
                .stream()
                .filter(coupon -> !receivedCouponIds.contains(coupon.getId()))
                .sorted(Comparator.comparing(Coupon::getAmount).reversed())
                .map(coupon -> userDataSupport.toCouponVO(coupon, null))
                .toList();
    }

    @Override
    public List<CouponVO> listAvailableCouponsForOrder(Long serviceId, BigDecimal amount) {
        Long userId = userDataSupport.currentUserId();
        ServiceItem serviceItem = userDataSupport.requireService(serviceId);

        return userCouponMapper.selectList(new LambdaQueryWrapper<UserCoupon>()
                        .eq(UserCoupon::getUserId, userId))
                .stream()
                .map(userCoupon -> {
                    Coupon coupon = couponMapper.selectById(userCoupon.getCouponId());
                    return coupon == null ? null : userDataSupport.toCouponVO(coupon, userCoupon);
                })
                .filter(java.util.Objects::nonNull)
                .filter(item -> Constants.COUPON_UNUSED.equals(item.getStatus()))
                .filter(item -> {
                    Coupon coupon = couponMapper.selectById(item.getId());
                    return userDataSupport.couponMatchesService(coupon, serviceItem, amount);
                })
                .sorted(Comparator.comparing(CouponVO::getAmount).reversed())
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void receive(Long couponId) {
        Long userId = userDataSupport.currentUserId();
        Coupon coupon = couponMapper.selectById(couponId);
        if (coupon == null || Integer.valueOf(1).equals(coupon.getDeleted())) {
            throw new BusinessException("优惠券不存在");
        }
        if (!"enabled".equals(coupon.getStatus())) {
            throw new BusinessException("当前优惠券不可领取");
        }
        if (coupon.getEndTime() != null && coupon.getEndTime().isBefore(LocalDateTime.now())) {
            throw new BusinessException("优惠券已过期");
        }
        if (coupon.getReceivedCount() >= coupon.getTotalCount()) {
            throw new BusinessException("优惠券已领完");
        }

        Long receivedCount = userCouponMapper.selectCount(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getUserId, userId)
                .eq(UserCoupon::getCouponId, couponId));
        if (receivedCount != null && receivedCount > 0) {
            throw new BusinessException("你已经领取过这张优惠券");
        }

        UserCoupon userCoupon = new UserCoupon();
        userCoupon.setUserId(userId);
        userCoupon.setCouponId(couponId);
        userCoupon.setStatus(Constants.COUPON_UNUSED);
        userCoupon.setReceiveTime(LocalDateTime.now());
        userCoupon.setDeleted(0);
        userCouponMapper.insert(userCoupon);

        coupon.setReceivedCount(coupon.getReceivedCount() + 1);
        couponMapper.updateById(coupon);
    }
}
