package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class OrderQueryDTO {

    private String keyword;
    private String orderNo;
    private Long userId;
    private String userKeyword;
    private Long merchantId;
    private String merchantKeyword;
    private Long categoryId;
    private String categoryType;
    private String orderStatus;
    private String payStatus;
    private LocalDate startDate;
    private LocalDate endDate;
    private long page = 1L;
    private long size = 10L;
}
