package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class OrderTrackVO {

    private Long orderId;
    private String orderNo;
    private String status;
    private List<Map<String, Object>> timeline;
}
