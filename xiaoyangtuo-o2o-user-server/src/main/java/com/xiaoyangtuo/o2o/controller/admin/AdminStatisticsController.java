package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.AdminStatisticsService;
import com.xiaoyangtuo.o2o.vo.AdminStatisticsVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/statistics")
public class AdminStatisticsController {

    private final AdminStatisticsService adminStatisticsService;

    public AdminStatisticsController(AdminStatisticsService adminStatisticsService) {
        this.adminStatisticsService = adminStatisticsService;
    }

    @GetMapping("/overview")
    public Result<AdminStatisticsVO> overview() {
        return Result.success(adminStatisticsService.overview());
    }

    @GetMapping("/charts")
    public Result<AdminStatisticsVO> charts() {
        return Result.success(adminStatisticsService.charts());
    }
}
