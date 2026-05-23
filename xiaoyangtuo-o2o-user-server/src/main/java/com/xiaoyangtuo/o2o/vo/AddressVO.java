package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AddressVO {

    private Long id;
    private String contactName;
    private String contactPhone;
    private String area;
    private String detail;
    private String doorNo;
    private BigDecimal longitude;
    private BigDecimal latitude;
    private Boolean isDefault;
    private String fullAddress;
}
