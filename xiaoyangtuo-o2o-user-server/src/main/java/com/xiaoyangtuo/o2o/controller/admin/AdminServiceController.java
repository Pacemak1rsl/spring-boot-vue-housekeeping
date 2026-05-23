package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ServiceAuditDTO;
import com.xiaoyangtuo.o2o.dto.ServiceQueryDTO;
import com.xiaoyangtuo.o2o.service.AdminServiceManageService;
import com.xiaoyangtuo.o2o.vo.AdminServiceVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/services")
public class AdminServiceController {

    private final AdminServiceManageService adminServiceManageService;

    public AdminServiceController(AdminServiceManageService adminServiceManageService) {
        this.adminServiceManageService = adminServiceManageService;
    }

    @GetMapping
    public Result<PageResult<AdminServiceVO>> list(ServiceQueryDTO dto) {
        return Result.success(adminServiceManageService.list(dto));
    }

    @GetMapping("/{id}")
    public Result<AdminServiceVO> detail(@PathVariable Long id) {
        return Result.success(adminServiceManageService.detail(id));
    }

    @PutMapping("/{id}/offline")
    public Result<Void> offline(@PathVariable Long id, @RequestBody(required = false) ServiceAuditDTO dto) {
        adminServiceManageService.offline(id, dto);
        return Result.success();
    }
}
