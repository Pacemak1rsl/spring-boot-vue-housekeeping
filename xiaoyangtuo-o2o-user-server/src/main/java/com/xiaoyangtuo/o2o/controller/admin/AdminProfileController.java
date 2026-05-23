package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.AdminPasswordUpdateDTO;
import com.xiaoyangtuo.o2o.dto.AdminProfileUpdateDTO;
import com.xiaoyangtuo.o2o.service.AdminProfileService;
import com.xiaoyangtuo.o2o.vo.AdminProfileVO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/admin/profile")
public class AdminProfileController {

    private final AdminProfileService adminProfileService;

    public AdminProfileController(AdminProfileService adminProfileService) {
        this.adminProfileService = adminProfileService;
    }

    @GetMapping
    public Result<AdminProfileVO> profile() {
        return Result.success(adminProfileService.profile());
    }

    @PutMapping
    public Result<AdminProfileVO> update(@Valid @RequestBody AdminProfileUpdateDTO dto) {
        return Result.success(adminProfileService.update(dto));
    }

    @PutMapping("/password")
    public Result<Void> updatePassword(@Valid @RequestBody AdminPasswordUpdateDTO dto) {
        adminProfileService.updatePassword(dto);
        return Result.success();
    }
}
