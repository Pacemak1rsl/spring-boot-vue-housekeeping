package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class AdminServiceVO {

    private Long id;
    private Long merchantId;
    private Long shopId;
    private Long categoryId;
    private String name;
    private String merchantName;
    private String shopName;
    private String categoryName;
    private String categoryType;
    private String coverImage;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String duration;
    private String serviceArea;
    private String description;
    private String detail;
    private String tags;
    private BigDecimal score;
    private Integer sales;
    private String reviewStatus;
    private String saleStatus;
    private String rejectReason;
    private String status;
    private String statusText;
    private LocalDateTime updateTime;
    private List<Map<String, Object>> optionConfigs;
}
