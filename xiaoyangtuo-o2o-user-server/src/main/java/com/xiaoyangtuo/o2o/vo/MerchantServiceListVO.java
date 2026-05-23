package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MerchantServiceListVO {

    private Long id;
    private String name;
    private String categoryName;
    private String categoryType;
    private String coverImage;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String duration;
    private Integer sales;
    private BigDecimal score;
    private String reviewStatus;
    private String saleStatus;
    private String rejectReason;
    private String status;
    private List<String> tags;
    private LocalDateTime updateTime;
}
