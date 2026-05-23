package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserLoginDTO {

    @NotBlank(message = "登录类型不能为空")
    private String loginType;

    @NotBlank(message = "手机号或账号不能为空")
    private String phone;

    private String password;

    private String smsCode;
}
