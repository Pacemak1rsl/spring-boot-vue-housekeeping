package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

@Data
public class ServiceQueryDTO {

    private String keyword;
    private Long categoryId;
    private String categoryType;
    private Long merchantId;
    private String reviewStatus;
    private String saleStatus;
    private String status;
    private long page = 1L;
    private long size = 10L;
}
