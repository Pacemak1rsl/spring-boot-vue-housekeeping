package com.xiaoyangtuo.o2o.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("merchant")
public class Merchant extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String account;
    private String password;
    private String merchantName;
    private String contactName;
    private String phone;
    private String avatar;
    private String status;
    private String auditStatus;
    private LocalDateTime lastLoginTime;
}
