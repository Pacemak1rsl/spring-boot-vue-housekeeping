package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminOrderDetailVO {

    private Map<String, Object> orderInfo;
    private Map<String, Object> userInfo;
    private Map<String, Object> merchantInfo;
    private Map<String, Object> shopInfo;
    private Map<String, Object> serviceInfo;
    private List<Map<String, Object>> serviceOptions;
    private Map<String, Object> paymentInfo;
    private Map<String, Object> refundInfo;
    private AdminReviewVO review;
    private List<Map<String, Object>> timeline;
}
