package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class OrderDetailVO {

    private Map<String, Object> orderInfo;
    private List<Map<String, Object>> serviceOptions;
    private Map<String, Object> paymentInfo;
    private ReviewVO review;
    private List<Map<String, Object>> timeline;
}
