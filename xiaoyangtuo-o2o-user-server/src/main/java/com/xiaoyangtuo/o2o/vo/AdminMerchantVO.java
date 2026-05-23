package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class AdminMerchantVO {

    private Long id;
    private String account;
    private String name;
    private String merchantName;
    private String contactName;
    private String phone;
    private String avatar;
    private String status;
    private String statusText;
    private String auditStatus;
    private String auditStatusText;
    private String businessStatus;
    private String shopName;
    private String shopStatus;
    private String address;
    private List<String> mainServices;
    private BigDecimal score;
    private Long serviceCount;
    private Long orderCount;
    private Long reviewCount;
    private BigDecimal revenue;
    private LocalDateTime registerTime;
    private LocalDateTime createTime;
}
