package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.MerchantCouponDTO;
import com.xiaoyangtuo.o2o.service.MerchantCouponService;
import com.xiaoyangtuo.o2o.vo.MerchantCouponVO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/merchant/coupons")
public class MerchantCouponController {

    private final MerchantCouponService merchantCouponService;

    public MerchantCouponController(MerchantCouponService merchantCouponService) {
        this.merchantCouponService = merchantCouponService;
    }

    @GetMapping
    public Result<List<MerchantCouponVO>> list(@RequestParam(required = false) String status,
                                               @RequestParam(defaultValue = "1") long page,
                                               @RequestParam(defaultValue = "20") long size) {
        return Result.success(merchantCouponService.list(status, page, size));
    }

    @PostMapping
    public Result<MerchantCouponVO> create(@Valid @RequestBody MerchantCouponDTO dto) {
        return Result.success(merchantCouponService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<MerchantCouponVO> update(@PathVariable Long id, @Valid @RequestBody MerchantCouponDTO dto) {
        return Result.success(merchantCouponService.update(id, dto));
    }

    @PutMapping("/{id}/enable")
    public Result<MerchantCouponVO> enable(@PathVariable Long id) {
        return Result.success(merchantCouponService.enable(id));
    }

    @PutMapping("/{id}/disable")
    public Result<MerchantCouponVO> disable(@PathVariable Long id) {
        return Result.success(merchantCouponService.disable(id));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        merchantCouponService.delete(id);
        return Result.success();
    }
}
