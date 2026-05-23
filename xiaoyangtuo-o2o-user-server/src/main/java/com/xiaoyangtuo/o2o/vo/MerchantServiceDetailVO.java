package com.xiaoyangtuo.o2o.vo;

import com.xiaoyangtuo.o2o.dto.ServiceOptionConfigDTO;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
public class MerchantServiceDetailVO {

    private Long id;
    private Long categoryId;
    private String categoryName;
    private String categoryType;
    private String name;
    private String coverImage;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String duration;
    private String serviceArea;
    private String description;
    private String details;
    private List<String> tags;
    private List<String> process;
    private List<String> guarantee;
    private List<String> precautions;
    private BigDecimal score;
    private Integer sales;
    private String reviewStatus;
    private String saleStatus;
    private String rejectReason;
    private Map<String, Object> optionConfig;
    private List<ServiceOptionConfigDTO> optionConfigs;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
