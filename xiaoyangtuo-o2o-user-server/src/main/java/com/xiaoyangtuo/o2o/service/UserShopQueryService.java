package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.vo.ReviewVO;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;
import com.xiaoyangtuo.o2o.vo.ShopDetailVO;

import java.util.List;

public interface UserShopQueryService {

    ShopDetailVO getShopDetail(Long shopId);

    List<ServiceListVO> getShopServices(Long shopId);

    List<ReviewVO> getShopReviews(Long shopId);
}
