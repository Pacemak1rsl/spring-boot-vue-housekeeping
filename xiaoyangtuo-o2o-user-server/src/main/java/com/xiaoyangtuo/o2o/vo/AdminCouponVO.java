package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AdminCouponVO {

    private Long id;
    private String name;
    private String creatorType;
    private BigDecimal amount;
    private BigDecimal condition;
    private BigDecimal conditionAmount;
    private String applyCategory;
    private String applyServiceIds;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer totalCount;
    private Integer receivedCount;
    private Integer usedCount;
    private String status;
    private String statusText;
    private String instruction;
}
