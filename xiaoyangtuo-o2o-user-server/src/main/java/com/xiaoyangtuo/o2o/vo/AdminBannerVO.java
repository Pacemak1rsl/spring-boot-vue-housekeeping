package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

@Data
public class AdminBannerVO {

    private Long id;
    private String title;
    private String image;
    private String linkUrl;
    private Integer sort;
    private String status;
    private String statusText;
}
