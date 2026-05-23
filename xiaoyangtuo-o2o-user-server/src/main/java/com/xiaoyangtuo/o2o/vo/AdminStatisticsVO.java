package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class AdminStatisticsVO {

    private Long totalUsers;
    private Long totalMerchants;
    private Long totalShops;
    private Long totalServices;
    private Long totalOrders;
    private Long todayOrders;
    private BigDecimal todayPayAmount;
    private Long pendingMerchantCount;
    private Long pendingServiceCount;
    private Long pendingRefundCount;
    private Long refundingCount;
    private Long lowScoreCount;
    private Long reviewCount;

    private Long userCount;
    private Long merchantCount;
    private Long shopCount;
    private Long serviceCount;
    private Long orderCount;
    private Long todayOrderCount;
    private Long lowScoreReviewCount;

    private List<Map<String, Object>> userGrowth;
    private List<Map<String, Object>> userGrowthTrend;
    private List<Map<String, Object>> merchantGrowth;
    private List<Map<String, Object>> merchantGrowthTrend;
    private List<Map<String, Object>> orderTrend;
    private List<Map<String, Object>> revenueTrend;
    private List<Map<String, Object>> serviceCategoryPercent;
    private List<Map<String, Object>> orderStatusPercent;
    private List<Map<String, Object>> reviewScorePercent;
}
