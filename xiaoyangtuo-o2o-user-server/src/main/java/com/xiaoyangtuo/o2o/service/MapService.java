package com.xiaoyangtuo.o2o.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface MapService {

    List<Map<String, Object>> search(String keyword);

    Map<String, Object> reverse(BigDecimal lng, BigDecimal lat);

    Map<String, Object> distance(BigDecimal fromLng, BigDecimal fromLat, BigDecimal toLng, BigDecimal toLat);
}
