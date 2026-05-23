package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MerchantChatMessageVO {

    private Long id;
    private Long userId;
    private Long merchantId;
    private Long shopId;
    private String fromRole;
    private String content;
    private Integer readStatus;
    private LocalDateTime createTime;
}
