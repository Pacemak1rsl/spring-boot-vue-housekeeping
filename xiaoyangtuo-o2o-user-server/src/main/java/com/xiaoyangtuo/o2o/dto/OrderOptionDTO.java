package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrderOptionDTO {

    @NotBlank(message = "选项键不能为空")
    private String optionKey;

    @NotBlank(message = "选项名称不能为空")
    private String optionLabel;

    @NotBlank(message = "选项值不能为空")
    private String optionValue;
}
