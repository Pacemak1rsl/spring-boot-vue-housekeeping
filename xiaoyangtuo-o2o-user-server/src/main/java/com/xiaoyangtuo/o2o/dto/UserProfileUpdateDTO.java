package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserProfileUpdateDTO {

    @NotBlank(message = "用户名不能为空")
    private String username;

    private String avatar;

    private String gender;
}
