package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class AdminMerchantApplyVO {

    private Long id;
    private String account;
    private String shopName;
    private String contactName;
    private String phone;
    private String mainServiceType;
    private String mainServices;
    private String address;
    private String shopAddress;
    private String serviceArea;
    private String businessHours;
    private String description;
    private List<String> licenses;
    private String licenseImage;
    private String idCardImage;
    private String coverImage;
    private String status;
    private String statusText;
    private String rejectReason;
    private LocalDateTime createTime;
}
