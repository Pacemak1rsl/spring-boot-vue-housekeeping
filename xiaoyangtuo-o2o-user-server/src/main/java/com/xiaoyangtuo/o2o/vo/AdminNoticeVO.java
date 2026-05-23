package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdminNoticeVO {

    private Long id;
    private String title;
    private String content;
    private String position;
    private String positionText;
    private String status;
    private String statusText;
    private LocalDateTime publishTime;
}
