package com.xiaoyangtuo.o2o.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ShopUpdateDTO {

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
}
