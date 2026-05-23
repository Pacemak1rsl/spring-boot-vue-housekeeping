package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.OrderQueryDTO;
import com.xiaoyangtuo.o2o.dto.RefundHandleDTO;
import com.xiaoyangtuo.o2o.service.AdminOrderManageService;
import com.xiaoyangtuo.o2o.vo.AdminOrderDetailVO;
import com.xiaoyangtuo.o2o.vo.AdminOrderVO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Validated
@RestController
@RequestMapping("/api/admin/orders")
public class AdminOrderController {

    private final AdminOrderManageService adminOrderManageService;

    public AdminOrderController(AdminOrderManageService adminOrderManageService) {
        this.adminOrderManageService = adminOrderManageService;
    }

    @GetMapping
    public Result<PageResult<AdminOrderVO>> list(OrderQueryDTO dto) {
        return Result.success(adminOrderManageService.list(dto));
    }

    @GetMapping("/{id}")
    public Result<AdminOrderDetailVO> detail(@PathVariable Long id) {
        return Result.success(adminOrderManageService.detail(id));
    }

    @PutMapping("/{id}/mark-abnormal")
    public Result<Void> markAbnormal(@PathVariable Long id, @RequestBody Map<String, String> body) {
        adminOrderManageService.markAbnormal(id, body.getOrDefault("remark", "管理员标记异常"));
        return Result.success();
    }

    @PutMapping("/{id}/refund")
    public Result<Void> refund(@PathVariable Long id, @Valid @RequestBody RefundHandleDTO dto) {
        adminOrderManageService.refund(id, dto);
        return Result.success();
    }
}
