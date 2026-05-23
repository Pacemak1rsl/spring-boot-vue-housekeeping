package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
public class MerchantServiceCreateDTO {

    private Long categoryId;
    private String categoryType;
    private String categoryName;

    @NotBlank(message = "服务名称不能为空")
    private String name;

    private String coverImage;

    @NotNull(message = "服务价格不能为空")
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
    private Boolean submitReview;
    private Map<String, Object> optionConfig;
    private List<ServiceOptionConfigDTO> optionConfigs;
}
