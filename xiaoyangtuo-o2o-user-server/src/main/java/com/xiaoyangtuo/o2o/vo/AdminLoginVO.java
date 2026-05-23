package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

@Data
public class AdminLoginVO {

    private String token;
    private String role;
    private AdminProfileVO adminInfo;
}
