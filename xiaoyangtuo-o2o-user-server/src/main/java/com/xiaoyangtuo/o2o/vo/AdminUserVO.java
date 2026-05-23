package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class AdminUserVO {

    private Long id;
    private String username;
    private String nickname;
    private String phone;
    private String avatar;
    private String gender;
    private String city;
    private String remark;
    private String status;
    private String statusText;
    private LocalDateTime lastLoginTime;
    private LocalDateTime registerTime;
    private LocalDateTime createTime;
    private Long orderCount;
    private Long addressCount;
    private Long reviewCount;
    private List<Map<String, Object>> orders;
}
