package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ServiceListVO {

    private Long id;
    private String name;
    private String categoryName;
    private String categoryType;
    private String coverImage;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private BigDecimal score;
    private Integer sales;
    private BigDecimal distance;
    private String shopName;
    private String description;
    private List<String> tags;
}
