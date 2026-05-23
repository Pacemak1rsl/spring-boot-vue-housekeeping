package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.MerchantServiceCreateDTO;
import com.xiaoyangtuo.o2o.dto.MerchantServiceUpdateDTO;
import com.xiaoyangtuo.o2o.vo.MerchantServiceDetailVO;
import com.xiaoyangtuo.o2o.vo.MerchantServiceListVO;

import java.util.List;
import java.util.Map;

public interface MerchantServiceManageService {

    List<MerchantServiceListVO> list(String keyword, Long categoryId, String categoryType, String reviewStatus, String saleStatus, String status, long page, long size);

    MerchantServiceDetailVO detail(Long id);

    MerchantServiceDetailVO create(MerchantServiceCreateDTO dto);

    MerchantServiceDetailVO saveDraft(MerchantServiceCreateDTO dto);

    MerchantServiceDetailVO update(Long id, MerchantServiceUpdateDTO dto);

    MerchantServiceDetailVO submitReview(Long id);

    MerchantServiceDetailVO online(Long id);

    MerchantServiceDetailVO offline(Long id);

    void delete(Long id);

    Map<String, Object> options();
}
