package com.xiaoyangtuo.o2o.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("orders")
public class Orders extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNo;
    private Long userId;
    private Long merchantId;
    private Long shopId;
    private Long serviceId;
    private String serviceName;
    private String serviceImage;
    private String serviceCategory;
    private String userName;
    private String userPhone;
    private String serviceAddress;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private LocalDateTime appointmentTime;
    private String remark;
    private BigDecimal amount;
    private BigDecimal couponAmount;
    private BigDecimal platformDiscount;
    private Long userCouponId;
    private BigDecimal payAmount;
    private String payType;
    private String payStatus;
    private String orderStatus;
    private Integer abnormal;
    private String abnormalRemark;
    private LocalDateTime payTime;
    private LocalDateTime acceptTime;
    private LocalDateTime finishTime;
    private LocalDateTime cancelTime;
}
