package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.AdminAccountDTO;
import com.xiaoyangtuo.o2o.service.AdminAccountService;
import com.xiaoyangtuo.o2o.vo.AdminAccountVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/accounts")
public class AdminAccountController {

    private final AdminAccountService adminAccountService;

    public AdminAccountController(AdminAccountService adminAccountService) {
        this.adminAccountService = adminAccountService;
    }

    @GetMapping
    public Result<List<AdminAccountVO>> list() {
        return Result.success(adminAccountService.list());
    }

    @PostMapping
    public Result<AdminAccountVO> create(@RequestBody AdminAccountDTO dto) {
        return Result.success(adminAccountService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<AdminAccountVO> update(@PathVariable Long id, @RequestBody AdminAccountDTO dto) {
        return Result.success(adminAccountService.update(id, dto));
    }

    @PutMapping("/{id}/enable")
    public Result<Void> enable(@PathVariable Long id) {
        adminAccountService.enable(id);
        return Result.success();
    }

    @PutMapping("/{id}/disable")
    public Result<Void> disable(@PathVariable Long id) {
        adminAccountService.disable(id);
        return Result.success();
    }
}
