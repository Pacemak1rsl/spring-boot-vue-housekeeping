package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.CouponDTO;
import com.xiaoyangtuo.o2o.vo.AdminCouponVO;

public interface AdminCouponManageService {

    PageResult<AdminCouponVO> list(String keyword, String creatorType, String status, long page, long size);

    AdminCouponVO create(CouponDTO dto);

    AdminCouponVO update(Long id, CouponDTO dto);

    void enable(Long id);

    void disable(Long id);

    void delete(Long id);
}
