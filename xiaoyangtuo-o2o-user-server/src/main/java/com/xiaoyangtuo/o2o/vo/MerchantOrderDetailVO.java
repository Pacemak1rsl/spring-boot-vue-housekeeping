package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class MerchantOrderDetailVO {

    private Long id;
    private String orderNo;
    private String serviceName;
    private String serviceImage;
    private String serviceCategory;
    private String userName;
    private String userPhone;
    private String serviceAddress;
    private LocalDateTime appointmentTime;
    private String remark;
    private BigDecimal amount;
    private BigDecimal couponAmount;
    private BigDecimal payAmount;
    private String payType;
    private String payStatus;
    private String orderStatus;
    private String status;
    private LocalDateTime createTime;
    private LocalDateTime payTime;
    private LocalDateTime acceptTime;
    private LocalDateTime finishTime;
    private LocalDateTime cancelTime;
    private Map<String, Object> serviceOptions;
    private List<Map<String, Object>> timeline;
    private MerchantReviewVO review;
}
