package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.UserCouponService;
import com.xiaoyangtuo.o2o.vo.CouponVO;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/user/coupons")
public class UserCouponController {

    private final UserCouponService userCouponService;

    public UserCouponController(UserCouponService userCouponService) {
        this.userCouponService = userCouponService;
    }

    @GetMapping
    public Result<List<CouponVO>> list(@RequestParam(defaultValue = "all") String status) {
        return Result.success(userCouponService.listUserCoupons(status));
    }

    @GetMapping("/available")
    public Result<List<CouponVO>> available() {
        return Result.success(userCouponService.listAvailableCoupons());
    }

    @GetMapping("/order-available")
    public Result<List<CouponVO>> orderAvailable(@RequestParam Long serviceId, @RequestParam BigDecimal amount) {
        return Result.success(userCouponService.listAvailableCouponsForOrder(serviceId, amount));
    }

    @PostMapping("/{couponId}/receive")
    public Result<Void> receive(@PathVariable Long couponId) {
        userCouponService.receive(couponId);
        return Result.success();
    }
}
