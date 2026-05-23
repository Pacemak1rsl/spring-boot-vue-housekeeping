package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdminProfileVO {

    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private String phone;
    private String status;
    private String role;
    private LocalDateTime lastLoginTime;
    private LocalDateTime createTime;
}
