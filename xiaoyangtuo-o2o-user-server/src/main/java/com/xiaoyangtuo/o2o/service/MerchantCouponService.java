package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.MerchantCouponDTO;
import com.xiaoyangtuo.o2o.vo.MerchantCouponVO;

import java.util.List;

public interface MerchantCouponService {

    List<MerchantCouponVO> list(String status, long page, long size);

    MerchantCouponVO create(MerchantCouponDTO dto);

    MerchantCouponVO update(Long id, MerchantCouponDTO dto);

    MerchantCouponVO enable(Long id);

    MerchantCouponVO disable(Long id);

    void delete(Long id);
}
