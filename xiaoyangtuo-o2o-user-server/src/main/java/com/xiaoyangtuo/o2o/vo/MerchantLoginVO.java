package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

@Data
public class MerchantLoginVO {

    private String token;
    private String role;
    private MerchantProfileVO merchantInfo;
}
