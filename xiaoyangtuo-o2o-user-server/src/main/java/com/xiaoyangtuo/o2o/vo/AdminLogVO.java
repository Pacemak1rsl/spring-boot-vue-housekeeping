package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdminLogVO {

    private Long id;
    private String operator;
    private String operatorName;
    private String module;
    private String operation;
    private String content;
    private String ip;
    private String status;
    private String result;
    private LocalDateTime createTime;
}
