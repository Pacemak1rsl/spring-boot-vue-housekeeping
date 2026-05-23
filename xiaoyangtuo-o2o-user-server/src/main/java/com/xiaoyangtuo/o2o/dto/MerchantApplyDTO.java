package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MerchantApplyDTO {

    @NotBlank(message = "登录账号不能为空")
    private String account;

    @NotBlank(message = "登录密码不能为空")
    private String password;

    @NotBlank(message = "店铺名称不能为空")
    private String shopName;

    @NotBlank(message = "联系人不能为空")
    private String contactName;

    @NotBlank(message = "联系电话不能为空")
    private String phone;

    private String mainServices;
    private String shopAddress;
    private String serviceArea;
    private String businessHours;
    private String description;
    private String licenseImage;
    private String idCardImage;
    private String coverImage;
}
