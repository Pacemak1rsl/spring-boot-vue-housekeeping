package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class MerchantDashboardVO {

    private Integer todayOrders;
    private Integer pendingOrders;
    private BigDecimal monthRevenue;
    private Integer onlineServices;
    private BigDecimal shopScore;
    private Integer todayVisitors;
    private Integer totalOrders;
    private BigDecimal totalRevenue;
    private Integer totalReviews;
    private List<Map<String, Object>> orderTrend;
    private List<Map<String, Object>> serviceSalesRank;
    private List<MerchantOrderListVO> latestOrders;
    private List<MerchantReviewVO> latestReviews;
}
