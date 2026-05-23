package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.ReviewCreateDTO;
import com.xiaoyangtuo.o2o.vo.ReviewVO;

import java.util.List;

public interface UserReviewService {

    void create(ReviewCreateDTO dto);

    List<ReviewVO> myReviews();

    List<ReviewVO> serviceReviews(Long serviceId);

    List<ReviewVO> shopReviews(Long shopId);
}
