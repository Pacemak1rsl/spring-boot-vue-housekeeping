package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.OrderCreateDTO;
import com.xiaoyangtuo.o2o.vo.OrderDetailVO;
import com.xiaoyangtuo.o2o.vo.OrderListVO;
import com.xiaoyangtuo.o2o.vo.OrderTrackVO;

import java.util.Map;

public interface UserOrderService {

    Map<String, Object> create(OrderCreateDTO dto);

    PageResult<OrderListVO> list(String status, long page, long size);

    OrderDetailVO detail(Long orderId);

    OrderTrackVO track(Long orderId);

    OrderDetailVO cancel(Long orderId);

    OrderDetailVO refund(Long orderId);

    OrderDetailVO demoAccept(Long orderId);

    OrderDetailVO demoFinish(Long orderId);
}
