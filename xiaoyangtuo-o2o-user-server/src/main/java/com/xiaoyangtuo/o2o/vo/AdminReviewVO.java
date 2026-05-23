package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdminReviewVO {

    private Long id;
    private Long orderId;
    private String orderNo;
    private Long merchantId;
    private Long serviceId;
    private String userName;
    private String merchantName;
    private String serviceName;
    private Integer score;
    private Integer attitudeScore;
    private Integer qualityScore;
    private Integer punctualScore;
    private String content;
    private Boolean anonymous;
    private String reply;
    private LocalDateTime replyTime;
    private String status;
    private String statusText;
    private String complaint;
    private LocalDateTime createTime;
}
