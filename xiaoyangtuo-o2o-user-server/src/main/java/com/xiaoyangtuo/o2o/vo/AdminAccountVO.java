package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AdminAccountVO {

    private Long id;
    private String username;
    private String name;
    private String nickname;
    private String role;
    private String avatar;
    private String phone;
    private String status;
    private String statusText;
    private LocalDateTime createTime;
}
