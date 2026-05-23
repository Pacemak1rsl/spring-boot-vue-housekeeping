package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ShopDetailVO {

    private Long id;
    private Long merchantId;
    private String shopName;
    private String logo;
    private String cover;
    private String description;
    private String phone;
    private String address;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private String serviceArea;
    private String businessHours;
    private List<String> mainServices;
    private BigDecimal score;
    private String status;
    private List<ServiceListVO> services;
    private List<ReviewVO> reviews;
}
