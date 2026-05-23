package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

@Data
public class LoginVO {

    private String token;
    private String role;
    private UserProfileVO userInfo;
}
