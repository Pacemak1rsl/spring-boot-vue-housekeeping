package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MerchantApplyVO {

    private Long id;
    private String account;
    private String shopName;
    private String applyStatus;
    private String status;
    private String rejectReason;
    private String message;
    private LocalDateTime createTime;
}
