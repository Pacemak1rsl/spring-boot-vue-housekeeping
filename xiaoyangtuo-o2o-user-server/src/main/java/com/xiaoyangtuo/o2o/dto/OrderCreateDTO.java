package com.xiaoyangtuo.o2o.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderCreateDTO {

    @NotNull(message = "服务不能为空")
    private Long serviceId;

    @NotNull(message = "地址不能为空")
    private Long addressId;

    @NotNull(message = "预约时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime appointmentTime;

    private String remark;

    private Long couponId;

    @Valid
    private List<OrderOptionDTO> serviceOptions;
}
