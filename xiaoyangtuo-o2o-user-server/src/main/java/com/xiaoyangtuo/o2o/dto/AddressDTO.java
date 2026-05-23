package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AddressDTO {

    @NotBlank(message = "联系人不能为空")
    private String contactName;

    @NotBlank(message = "联系电话不能为空")
    private String contactPhone;

    @NotBlank(message = "地区不能为空")
    private String area;

    @NotBlank(message = "详细地址不能为空")
    private String detail;

    private String doorNo;

    private BigDecimal longitude;

    private BigDecimal latitude;

    @NotNull(message = "默认地址标记不能为空")
    private Boolean isDefault;
}
