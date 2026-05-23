package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MerchantCouponVO {

    private Long id;
    private String name;
    private BigDecimal amount;
    private BigDecimal condition;
    private String applyCategory;
    private List<String> applyServices;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer totalCount;
    private Integer receivedCount;
    private Integer usedCount;
    private String status;
    private String instruction;
}
