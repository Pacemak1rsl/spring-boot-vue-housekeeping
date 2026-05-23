package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ChatMessageVO {

    private Long id;
    private String sender;
    private String content;
    private LocalDateTime createTime;
    private Integer readStatus;
}
