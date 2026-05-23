package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReviewVO {

    private Long id;
    private Long orderId;
    private String orderNo;
    private Long serviceId;
    private String serviceName;
    private Long shopId;
    private String shopName;
    private String userName;
    private Integer score;
    private Integer attitudeScore;
    private Integer qualityScore;
    private Integer punctualScore;
    private String content;
    private Boolean anonymous;
    private String reply;
    private LocalDateTime replyTime;
    private String status;
    private LocalDateTime createTime;
}
