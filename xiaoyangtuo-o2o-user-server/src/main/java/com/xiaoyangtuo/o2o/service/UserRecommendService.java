package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.vo.ServiceListVO;

import java.util.List;

public interface UserRecommendService {

    List<ServiceListVO> recommendServices(String type);
}
