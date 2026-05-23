package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.MerchantOrderCancelDTO;
import com.xiaoyangtuo.o2o.vo.MerchantOrderDetailVO;
import com.xiaoyangtuo.o2o.vo.MerchantOrderListVO;

import java.time.LocalDate;
import java.util.List;

public interface MerchantOrderService {

    List<MerchantOrderListVO> list(String orderNo, String serviceName, String status, LocalDate startDate, LocalDate endDate, long page, long size);

    MerchantOrderDetailVO detail(Long id);

    MerchantOrderDetailVO accept(Long id);

    MerchantOrderDetailVO finish(Long id);

    MerchantOrderDetailVO cancel(Long id, MerchantOrderCancelDTO dto);
}
