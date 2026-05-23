package com.xiaoyangtuo.o2o.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("service_item")
public class ServiceItem extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long merchantId;
    private Long shopId;
    private Long categoryId;
    private String categoryName;
    private String categoryType;
    private String name;
    private String coverImage;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String duration;
    private String serviceArea;
    private String description;
    private String detail;
    private String processText;
    private String guaranteeText;
    private String precautionsText;
    private String tags;
    private BigDecimal score;
    private Integer sales;
    private BigDecimal distance;
    private String reviewStatus;
    private String saleStatus;
    private String rejectReason;
}
