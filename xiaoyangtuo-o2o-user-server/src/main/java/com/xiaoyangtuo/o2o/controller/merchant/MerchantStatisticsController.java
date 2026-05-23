package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.MerchantStatisticsService;
import com.xiaoyangtuo.o2o.vo.MerchantDashboardVO;
import com.xiaoyangtuo.o2o.vo.MerchantStatisticsVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/merchant/statistics")
public class MerchantStatisticsController {

    private final MerchantStatisticsService merchantStatisticsService;

    public MerchantStatisticsController(MerchantStatisticsService merchantStatisticsService) {
        this.merchantStatisticsService = merchantStatisticsService;
    }

    @GetMapping("/overview")
    public Result<MerchantDashboardVO> overview() {
        return Result.success(merchantStatisticsService.overview());
    }

    @GetMapping("/charts")
    public Result<MerchantStatisticsVO> charts() {
        return Result.success(merchantStatisticsService.charts());
    }
}
