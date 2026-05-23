package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AdminOrderVO {

    private Long id;
    private String orderNo;
    private Long userId;
    private String userName;
    private String userPhone;
    private Long merchantId;
    private String merchantName;
    private String shopName;
    private String serviceName;
    private String serviceCategory;
    private String categoryType;
    private BigDecimal payAmount;
    private String payType;
    private String payStatus;
    private String payStatusText;
    private String orderStatus;
    private String orderStatusText;
    private LocalDateTime appointmentTime;
    private LocalDateTime createTime;
}
