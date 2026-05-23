package com.xiaoyangtuo.o2o.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("review")
public class Review extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long orderId;
    private String orderNo;
    private Long userId;
    private Long merchantId;
    private Long shopId;
    private Long serviceId;
    private String serviceName;
    private String userName;
    private Integer score;
    private Integer attitudeScore;
    private Integer qualityScore;
    private Integer punctualScore;
    private String content;
    private Integer anonymous;
    private String reply;
    private LocalDateTime replyTime;
    private String status;
}
