package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.DecimalMin;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RefundHandleDTO {

    @DecimalMin(value = "0.01", message = "refundAmount must be positive")
    private BigDecimal refundAmount;

    private String refundReason;
    private String handleRemark;
}
