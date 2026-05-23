package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class MerchantOrderListVO {

    private Long id;
    private String orderNo;
    private String serviceName;
    private String serviceImage;
    private String userName;
    private String userPhone;
    private String serviceAddress;
    private LocalDateTime appointmentTime;
    private BigDecimal payAmount;
    private String payType;
    private String payStatus;
    private String orderStatus;
    private String status;
    private LocalDateTime createTime;
}
