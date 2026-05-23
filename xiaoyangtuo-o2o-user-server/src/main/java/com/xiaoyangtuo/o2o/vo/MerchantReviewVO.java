package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MerchantReviewVO {

    private Long id;
    private Long serviceId;
    private String orderNo;
    private String serviceName;
    private String userName;
    private Integer score;
    private Integer attitudeScore;
    private Integer qualityScore;
    private Integer punctualScore;
    private String content;
    private Boolean anonymous;
    private String reply;
    private LocalDateTime replyTime;
    private LocalDateTime createTime;
}
