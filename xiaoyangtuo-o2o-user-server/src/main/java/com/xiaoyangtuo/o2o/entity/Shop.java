package com.xiaoyangtuo.o2o.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("shop")
public class Shop extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long merchantId;
    private String shopName;
    private String logo;
    private String cover;
    private String description;
    private String phone;
    private String address;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private String serviceArea;
    private String businessHours;
    private String mainServices;
    private BigDecimal score;
    private String status;
}
