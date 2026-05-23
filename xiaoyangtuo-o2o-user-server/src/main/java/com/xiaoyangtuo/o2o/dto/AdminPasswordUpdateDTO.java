package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AdminPasswordUpdateDTO {

    @NotBlank(message = "oldPassword is required")
    private String oldPassword;

    @NotBlank(message = "newPassword is required")
    private String newPassword;
}
