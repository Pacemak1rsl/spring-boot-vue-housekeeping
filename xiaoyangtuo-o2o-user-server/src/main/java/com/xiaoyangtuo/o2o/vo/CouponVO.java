package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CouponVO {

    private Long id;
    private Long userCouponId;
    private String name;
    private BigDecimal amount;
    private BigDecimal conditionAmount;
    private String applyCategory;
    private String applyServiceIds;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer totalCount;
    private Integer receivedCount;
    private Integer usedCount;
    private String status;
    private String creatorType;
    private String displayLabel;
}
