package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

@Data
public class ServiceOptionConfigDTO {

    private String optionKey;
    private String optionLabel;
    private String optionType;
    private String optionValues;
    private Boolean required;
    private Integer sort;
}
