package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PayOrderDTO {

    @NotBlank(message = "支付方式不能为空")
    private String payType;
}
