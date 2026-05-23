package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ShopStatusDTO {

    @NotBlank(message = "店铺状态不能为空")
    private String status;
}
