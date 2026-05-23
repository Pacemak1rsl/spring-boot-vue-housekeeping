package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.MerchantQueryDTO;
import com.xiaoyangtuo.o2o.service.AdminMerchantManageService;
import com.xiaoyangtuo.o2o.vo.AdminMerchantVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/merchants")
public class AdminMerchantController {

    private final AdminMerchantManageService adminMerchantManageService;

    public AdminMerchantController(AdminMerchantManageService adminMerchantManageService) {
        this.adminMerchantManageService = adminMerchantManageService;
    }

    @GetMapping
    public Result<PageResult<AdminMerchantVO>> list(MerchantQueryDTO dto) {
        return Result.success(adminMerchantManageService.list(dto));
    }

    @GetMapping("/{id}")
    public Result<AdminMerchantVO> detail(@PathVariable Long id) {
        return Result.success(adminMerchantManageService.detail(id));
    }

    @PutMapping("/{id}/enable")
    public Result<Void> enable(@PathVariable Long id) {
        adminMerchantManageService.enable(id);
        return Result.success();
    }

    @PutMapping("/{id}/disable")
    public Result<Void> disable(@PathVariable Long id) {
        adminMerchantManageService.disable(id);
        return Result.success();
    }
}
