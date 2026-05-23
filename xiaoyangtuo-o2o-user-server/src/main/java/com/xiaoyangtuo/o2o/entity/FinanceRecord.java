package com.xiaoyangtuo.o2o.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("finance_record")
public class FinanceRecord extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;
    private String orderNo;
    private Long userId;
    private Long merchantId;
    private Long shopId;
    private String serviceName;
    private BigDecimal payAmount;
    private BigDecimal couponAmount;
    private BigDecimal platformDiscount;
    private BigDecimal actualAmount;
    private BigDecimal platformFee;
    private BigDecimal merchantAmount;
    private String payType;
    private String financeType;
    private String status;
}
