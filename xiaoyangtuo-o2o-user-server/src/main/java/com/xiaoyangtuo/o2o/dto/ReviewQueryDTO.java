package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

@Data
public class ReviewQueryDTO {

    private String keyword;
    private Long merchantId;
    private Long serviceId;
    private Integer score;
    private String status;
    private String replyStatus;
    private long page = 1L;
    private long size = 10L;
}
