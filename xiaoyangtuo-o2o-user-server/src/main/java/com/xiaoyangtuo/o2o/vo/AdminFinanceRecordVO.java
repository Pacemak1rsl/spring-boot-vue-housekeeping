package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AdminFinanceRecordVO {

    private Long id;
    private String orderNo;
    private String userName;
    private String merchantName;
    private String serviceName;
    private BigDecimal amount;
    private BigDecimal couponAmount;
    private BigDecimal payAmount;
    private String payType;
    private LocalDateTime payTime;
    private String refundStatus;
    private BigDecimal platformFee;
    private BigDecimal merchantSettlement;
}
