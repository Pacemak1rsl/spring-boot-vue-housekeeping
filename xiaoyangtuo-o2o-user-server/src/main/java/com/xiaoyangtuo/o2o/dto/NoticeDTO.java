package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NoticeDTO {

    private String title;
    private String content;
    private String position;
    private String status;
    private LocalDateTime publishTime;
}
