package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class ServiceDetailVO {

    private Map<String, Object> serviceInfo;
    private Map<String, Object> shopInfo;
    private List<Map<String, Object>> optionConfigs;
    private List<ReviewVO> reviews;
}
