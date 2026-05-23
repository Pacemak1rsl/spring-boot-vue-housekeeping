package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.PayOrderDTO;
import com.xiaoyangtuo.o2o.vo.OrderDetailVO;

import java.util.Map;

public interface UserPaymentService {

    OrderDetailVO pay(Long orderId, PayOrderDTO dto);

    Map<String, Object> createWechatPayOrder(Long orderId);

    Map<String, Object> queryWechatPayStatus(Long orderId);
}
