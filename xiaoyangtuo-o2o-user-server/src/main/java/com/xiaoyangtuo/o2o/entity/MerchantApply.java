package com.xiaoyangtuo.o2o.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("merchant_apply")
public class MerchantApply extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String account;
    private String password;
    private String shopName;
    private String contactName;
    private String phone;
    private String mainServices;
    private String shopAddress;
    private String serviceArea;
    private String businessHours;
    private String description;
    private String licenseImage;
    private String idCardImage;
    private String coverImage;
    private String applyStatus;
    private String rejectReason;
}
