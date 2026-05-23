package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.ReviewReplyDTO;
import com.xiaoyangtuo.o2o.vo.MerchantReviewVO;

import java.time.LocalDate;
import java.util.List;

public interface MerchantReviewService {

    List<MerchantReviewVO> list(Long serviceId, String serviceName, Integer score, Boolean replied, LocalDate startDate, LocalDate endDate, long page, long size);

    MerchantReviewVO reply(Long id, ReviewReplyDTO dto);
}
