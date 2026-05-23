package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReviewCreateDTO {

    @NotNull(message = "订单不能为空")
    private Long orderId;

    @NotNull(message = "评分不能为空")
    @Min(value = 1, message = "评分不能小于1")
    @Max(value = 5, message = "评分不能大于5")
    private Integer score;

    @NotNull(message = "服务态度评分不能为空")
    @Min(value = 1, message = "服务态度评分不能小于1")
    @Max(value = 5, message = "服务态度评分不能大于5")
    private Integer attitudeScore;

    @NotNull(message = "服务质量评分不能为空")
    @Min(value = 1, message = "服务质量评分不能小于1")
    @Max(value = 5, message = "服务质量评分不能大于5")
    private Integer qualityScore;

    @NotNull(message = "准时评分不能为空")
    @Min(value = 1, message = "准时评分不能小于1")
    @Max(value = 5, message = "准时评分不能大于5")
    private Integer punctualScore;

    @NotBlank(message = "评价内容不能为空")
    private String content;

    @NotNull(message = "匿名标记不能为空")
    private Boolean anonymous;
}
