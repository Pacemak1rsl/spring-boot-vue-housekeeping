package com.xiaoyangtuo.o2o.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MerchantCouponDTO {

    private String name;
    private BigDecimal amount;
    private BigDecimal conditionAmount;
    private BigDecimal condition;
    private String applyCategory;
    private String applyServiceIds;
    private List<String> applyServices;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    private Integer totalCount;
    private String instruction;
}
