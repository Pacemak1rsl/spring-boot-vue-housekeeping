package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

@Data
public class AdminCategoryVO {

    private Long id;
    private String name;
    private String code;
    private String categoryType;
    private String icon;
    private String image;
    private String description;
    private Integer sort;
    private String status;
    private String statusText;
}
