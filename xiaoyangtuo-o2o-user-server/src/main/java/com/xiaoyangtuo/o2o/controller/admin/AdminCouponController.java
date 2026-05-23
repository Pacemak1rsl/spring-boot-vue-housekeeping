package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.CouponDTO;
import com.xiaoyangtuo.o2o.service.AdminCouponManageService;
import com.xiaoyangtuo.o2o.vo.AdminCouponVO;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/coupons")
public class AdminCouponController {

    private final AdminCouponManageService adminCouponManageService;

    public AdminCouponController(AdminCouponManageService adminCouponManageService) {
        this.adminCouponManageService = adminCouponManageService;
    }

    @GetMapping
    public Result<PageResult<AdminCouponVO>> list(@RequestParam(required = false) String keyword,
                                                   @RequestParam(required = false) String creatorType,
                                                   @RequestParam(required = false) String status,
                                                   @RequestParam(defaultValue = "1") long page,
                                                   @RequestParam(defaultValue = "10") long size) {
        return Result.success(adminCouponManageService.list(keyword, creatorType, status, page, size));
    }

    @PostMapping
    public Result<AdminCouponVO> create(@RequestBody CouponDTO dto) {
        return Result.success(adminCouponManageService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<AdminCouponVO> update(@PathVariable Long id, @RequestBody CouponDTO dto) {
        return Result.success(adminCouponManageService.update(id, dto));
    }

    @PutMapping("/{id}/enable")
    public Result<Void> enable(@PathVariable Long id) {
        adminCouponManageService.enable(id);
        return Result.success();
    }

    @PutMapping("/{id}/disable")
    public Result<Void> disable(@PathVariable Long id) {
        adminCouponManageService.disable(id);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        adminCouponManageService.delete(id);
        return Result.success();
    }
}
