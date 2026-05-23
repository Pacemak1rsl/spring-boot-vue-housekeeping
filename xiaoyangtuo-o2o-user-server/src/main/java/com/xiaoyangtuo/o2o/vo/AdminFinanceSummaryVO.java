package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AdminFinanceSummaryVO {

    private BigDecimal totalAmount;
    private BigDecimal todayAmount;
    private BigDecimal monthAmount;
    private BigDecimal orderAmount;
    private BigDecimal refundAmount;
    private BigDecimal actualAmount;
    private BigDecimal platformFee;
    private BigDecimal merchantAmount;

    private BigDecimal totalTransaction;
    private BigDecimal todayRevenue;
    private BigDecimal monthRevenue;
    private BigDecimal actualRevenue;
    private BigDecimal merchantSettlement;
    private BigDecimal orderTotalAmount;
}
