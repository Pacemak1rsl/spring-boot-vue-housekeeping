package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.vo.CategoryVO;
import com.xiaoyangtuo.o2o.vo.ReviewVO;
import com.xiaoyangtuo.o2o.vo.ServiceDetailVO;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface UserServiceQueryService {

    Map<String, Object> getHomeData();

    List<CategoryVO> getCategories();

    PageResult<ServiceListVO> getServices(String keyword, Long categoryId, BigDecimal minPrice, BigDecimal maxPrice,
                                          BigDecimal score, BigDecimal distance, String sort, long page, long size);

    ServiceDetailVO getServiceDetail(Long serviceId);

    List<ReviewVO> getServiceReviews(Long serviceId);
}
