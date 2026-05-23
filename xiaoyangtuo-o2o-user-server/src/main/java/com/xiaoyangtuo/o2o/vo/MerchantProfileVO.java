package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MerchantProfileVO {

    private Long id;
    private String account;
    private String merchantName;
    private String name;
    private String contactName;
    private String phone;
    private String avatar;
    private String status;
    private String auditStatus;
    private LocalDateTime lastLoginTime;
}
