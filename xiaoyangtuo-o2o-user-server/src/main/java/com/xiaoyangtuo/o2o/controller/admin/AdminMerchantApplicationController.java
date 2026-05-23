package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.MerchantAuditDTO;
import com.xiaoyangtuo.o2o.service.AdminMerchantAuditService;
import com.xiaoyangtuo.o2o.vo.AdminMerchantApplyVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/merchant-applications")
public class AdminMerchantApplicationController {

    private final AdminMerchantAuditService adminMerchantAuditService;

    public AdminMerchantApplicationController(AdminMerchantAuditService adminMerchantAuditService) {
        this.adminMerchantAuditService = adminMerchantAuditService;
    }

    @GetMapping
    public Result<PageResult<AdminMerchantApplyVO>> list(@RequestParam(required = false) String keyword,
                                                          @RequestParam(required = false) String status,
                                                          @RequestParam(defaultValue = "1") long page,
                                                          @RequestParam(defaultValue = "10") long size) {
        return Result.success(adminMerchantAuditService.list(keyword, status, page, size));
    }

    @GetMapping("/{id}")
    public Result<AdminMerchantApplyVO> detail(@PathVariable Long id) {
        return Result.success(adminMerchantAuditService.detail(id));
    }

    @PutMapping("/{id}/approve")
    public Result<Void> approve(@PathVariable Long id) {
        adminMerchantAuditService.approve(id);
        return Result.success();
    }

    @PutMapping("/{id}/reject")
    public Result<Void> reject(@PathVariable Long id, @RequestBody MerchantAuditDTO dto) {
        adminMerchantAuditService.reject(id, dto);
        return Result.success();
    }
}
