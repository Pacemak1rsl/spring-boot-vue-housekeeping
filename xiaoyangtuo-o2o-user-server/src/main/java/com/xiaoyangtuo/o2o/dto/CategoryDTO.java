package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CategoryDTO {

    @NotBlank(message = "name is required")
    private String name;

    private String code;
    private String categoryType;
    private String icon;
    private String image;
    private String description;

    @NotNull(message = "sort is required")
    private Integer sort;

    private String status;
}
