package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class MerchantStatisticsVO {

    private Integer totalOrders;
    private BigDecimal totalRevenue;
    private BigDecimal averageTicket;
    private Integer onlineServices;
    private BigDecimal shopScore;
    private Integer repurchaseRate;
    private List<Map<String, Object>> orderTrend;
    private List<Map<String, Object>> revenueTrend;
    private List<Map<String, Object>> serviceSalesRank;
    private List<Map<String, Object>> orderStatusPercent;
    private List<Map<String, Object>> categoryRevenuePercent;
}
