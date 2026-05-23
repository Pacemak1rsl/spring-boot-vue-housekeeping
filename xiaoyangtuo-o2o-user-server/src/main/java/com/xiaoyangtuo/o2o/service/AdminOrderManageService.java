package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.OrderQueryDTO;
import com.xiaoyangtuo.o2o.dto.RefundHandleDTO;
import com.xiaoyangtuo.o2o.vo.AdminOrderDetailVO;
import com.xiaoyangtuo.o2o.vo.AdminOrderVO;

public interface AdminOrderManageService {

    PageResult<AdminOrderVO> list(OrderQueryDTO dto);

    AdminOrderDetailVO detail(Long id);

    void markAbnormal(Long id, String remark);

    void refund(Long id, RefundHandleDTO dto);
}
