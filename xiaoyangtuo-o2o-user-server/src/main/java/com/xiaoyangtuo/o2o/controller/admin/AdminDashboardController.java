package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.AdminStatisticsService;
import com.xiaoyangtuo.o2o.service.AdminSettingsService;
import com.xiaoyangtuo.o2o.vo.AdminDashboardVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/dashboard")
public class AdminDashboardController {

    private final AdminStatisticsService adminStatisticsService;
    private final AdminSettingsService adminSettingsService;

    public AdminDashboardController(AdminStatisticsService adminStatisticsService,
                                     AdminSettingsService adminSettingsService) {
        this.adminStatisticsService = adminStatisticsService;
        this.adminSettingsService = adminSettingsService;
    }

    @GetMapping("/overview")
    public Result<AdminDashboardVO> overview() {
        return Result.success(adminStatisticsService.dashboardOverview());
    }

    @GetMapping("/charts")
    public Result<AdminDashboardVO> charts() {
        return Result.success(adminStatisticsService.dashboardCharts());
    }

    @GetMapping("/options")
    public Result<Map<String, Object>> options() {
        return Result.success(adminSettingsService.getOptions());
    }
}
