package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.vo.CouponVO;

import java.math.BigDecimal;
import java.util.List;

public interface UserCouponService {

    List<CouponVO> listUserCoupons(String status);

    List<CouponVO> listAvailableCoupons();

    List<CouponVO> listAvailableCouponsForOrder(Long serviceId, BigDecimal amount);

    void receive(Long couponId);
}
