package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MerchantLoginDTO {

    @NotBlank(message = "商家账号不能为空")
    private String account;

    @NotBlank(message = "登录密码不能为空")
    private String password;
}
