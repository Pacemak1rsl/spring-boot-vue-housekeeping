package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

@Data
public class UserProfileVO {

    private Long id;
    private String username;
    private String phone;
    private String avatar;
    private String gender;
    private String status;
    private Long orderCount;
    private Long couponCount;
    private Long reviewCount;
}
