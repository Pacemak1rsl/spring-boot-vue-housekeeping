package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SmsSendDTO {

    @NotBlank(message = "手机号不能为空")
    private String phone;

    @NotBlank(message = "短信场景不能为空")
    private String scene;
}
