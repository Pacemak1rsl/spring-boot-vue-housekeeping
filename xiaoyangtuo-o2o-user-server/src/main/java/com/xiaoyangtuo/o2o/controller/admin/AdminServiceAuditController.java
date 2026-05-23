package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ServiceAuditDTO;
import com.xiaoyangtuo.o2o.dto.ServiceQueryDTO;
import com.xiaoyangtuo.o2o.service.AdminServiceAuditService;
import com.xiaoyangtuo.o2o.vo.AdminServiceVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/service-audits")
public class AdminServiceAuditController {

    private final AdminServiceAuditService adminServiceAuditService;

    public AdminServiceAuditController(AdminServiceAuditService adminServiceAuditService) {
        this.adminServiceAuditService = adminServiceAuditService;
    }

    @GetMapping
    public Result<PageResult<AdminServiceVO>> list(ServiceQueryDTO dto) {
        return Result.success(adminServiceAuditService.list(dto));
    }

    @PutMapping("/{id}/approve")
    public Result<Void> approve(@PathVariable Long id) {
        adminServiceAuditService.approve(id);
        return Result.success();
    }

    @PutMapping("/{id}/reject")
    public Result<Void> reject(@PathVariable Long id, @RequestBody ServiceAuditDTO dto) {
        adminServiceAuditService.reject(id, dto);
        return Result.success();
    }
}
