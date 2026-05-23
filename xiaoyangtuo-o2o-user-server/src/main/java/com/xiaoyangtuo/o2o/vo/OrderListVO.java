package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class OrderListVO {

    private Long id;
    private String orderNo;
    private Long serviceId;
    private String serviceName;
    private String categoryType;
    private String categoryName;
    private Long shopId;
    private String shopName;
    private String coverImage;
    private String contactName;
    private String contactPhone;
    private String serviceAddress;
    private LocalDateTime appointmentTime;
    private BigDecimal amount;
    private BigDecimal couponAmount;
    private BigDecimal payAmount;
    private String payType;
    private String status;
    private String statusLabel;
    private LocalDateTime createTime;
    private LocalDateTime payTime;
    private LocalDateTime acceptTime;
    private LocalDateTime finishTime;
    private LocalDateTime cancelTime;
    private List<Map<String, Object>> timeline;
}
