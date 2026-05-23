package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.SystemConfigDTO;
import com.xiaoyangtuo.o2o.service.AdminSettingsService;
import com.xiaoyangtuo.o2o.vo.AdminSettingsVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/settings")
public class AdminSettingsController {

    private final AdminSettingsService adminSettingsService;

    public AdminSettingsController(AdminSettingsService adminSettingsService) {
        this.adminSettingsService = adminSettingsService;
    }

    @GetMapping
    public Result<AdminSettingsVO> getSettings() {
        return Result.success(adminSettingsService.getSettings());
    }

    @PutMapping
    public Result<AdminSettingsVO> saveSettings(@RequestBody List<SystemConfigDTO> dtos) {
        return Result.success(adminSettingsService.saveSettings(dtos));
    }
}
