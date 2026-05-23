package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

@Data
public class UserQueryDTO {

    private String keyword;
    private String status;
    private long page = 1L;
    private long size = 10L;
}
