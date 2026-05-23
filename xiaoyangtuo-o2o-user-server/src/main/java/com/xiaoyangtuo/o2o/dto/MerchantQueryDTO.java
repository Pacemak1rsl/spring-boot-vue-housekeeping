package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

@Data
public class MerchantQueryDTO {

    private String keyword;
    private String status;
    private String auditStatus;
    private long page = 1L;
    private long size = 10L;
}
