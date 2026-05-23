package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class CouponDTO {

    private String name;
    private BigDecimal amount;
    private BigDecimal conditionAmount;
    private BigDecimal condition;
    private String applyCategory;
    private String applyServiceIds;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer totalCount;
    private String status;
    private String instruction;
}
