package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.AdminFinanceService;
import com.xiaoyangtuo.o2o.vo.AdminFinanceRecordVO;
import com.xiaoyangtuo.o2o.vo.AdminFinanceSummaryVO;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/finance")
public class AdminFinanceController {

    private final AdminFinanceService adminFinanceService;

    public AdminFinanceController(AdminFinanceService adminFinanceService) {
        this.adminFinanceService = adminFinanceService;
    }

    @GetMapping("/summary")
    public Result<AdminFinanceSummaryVO> summary() {
        return Result.success(adminFinanceService.summary());
    }

    @GetMapping("/records")
    public Result<PageResult<AdminFinanceRecordVO>> records(@RequestParam(required = false) String orderNo,
                                                             @RequestParam(required = false) Long merchantId,
                                                             @RequestParam(required = false) String payType,
                                                             @RequestParam(required = false) String financeType,
                                                             @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                             @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                                                             @RequestParam(defaultValue = "1") long page,
                                                             @RequestParam(defaultValue = "10") long size) {
        return Result.success(adminFinanceService.records(orderNo, merchantId, payType, financeType, startDate, endDate, page, size));
    }

    @GetMapping("/charts")
    public Result<Map<String, List<Map<String, Object>>>> charts() {
        return Result.success(adminFinanceService.charts());
    }
}
