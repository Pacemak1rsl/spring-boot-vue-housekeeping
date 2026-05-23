package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.MerchantOrderCancelDTO;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.service.MerchantOrderService;
import com.xiaoyangtuo.o2o.vo.MerchantOrderDetailVO;
import com.xiaoyangtuo.o2o.vo.MerchantOrderListVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class MerchantOrderServiceImpl implements MerchantOrderService {

    private final OrdersMapper ordersMapper;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantOrderServiceImpl(OrdersMapper ordersMapper, MerchantDataSupport merchantDataSupport) {
        this.ordersMapper = ordersMapper;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    public List<MerchantOrderListVO> list(String orderNo,
                                          String serviceName,
                                          String status,
                                          LocalDate startDate,
                                          LocalDate endDate,
                                          long page,
                                          long size) {
        List<MerchantOrderListVO> result = ordersMapper.selectList(new LambdaQueryWrapper<Orders>()
                        .eq(Orders::getMerchantId, merchantDataSupport.currentMerchantId()))
                .stream()
                .filter(item -> StringUtils.isBlank(orderNo) || StringUtils.contains(item.getOrderNo(), orderNo))
                .filter(item -> StringUtils.isBlank(serviceName) || StringUtils.contains(item.getServiceName(), serviceName))
                .filter(item -> StringUtils.isBlank(status) ? !Constants.ORDER_PENDING_PAYMENT.equals(item.getOrderStatus()) : StringUtils.equals(item.getOrderStatus(), status))
                .filter(item -> inDateRange(item.getCreateTime(), startDate, endDate))
                .map(merchantDataSupport::toMerchantOrderListVO)
                .sorted(Comparator.comparing(MerchantOrderListVO::getCreateTime, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .toList();
        return paginate(result, page, size);
    }

    @Override
    public MerchantOrderDetailVO detail(Long id) {
        return merchantDataSupport.toMerchantOrderDetailVO(merchantDataSupport.requireOrderOwned(merchantDataSupport.currentMerchantId(), id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantOrderDetailVO accept(Long id) {
        Orders order = merchantDataSupport.requireOrderOwned(merchantDataSupport.currentMerchantId(), id);
        if (!Constants.ORDER_PENDING_ACCEPT.equals(order.getOrderStatus())) {
            throw new BusinessException("只有待接单订单才能确认接单");
        }
        if (!Constants.PAY_PAID.equals(order.getPayStatus())) {
            throw new BusinessException("订单尚未支付成功");
        }
        order.setOrderStatus(Constants.ORDER_IN_SERVICE);
        order.setAcceptTime(LocalDateTime.now());
        ordersMapper.updateById(order);
        return merchantDataSupport.toMerchantOrderDetailVO(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantOrderDetailVO finish(Long id) {
        Orders order = merchantDataSupport.requireOrderOwned(merchantDataSupport.currentMerchantId(), id);
        if (!Constants.ORDER_IN_SERVICE.equals(order.getOrderStatus())) {
            throw new BusinessException("只有服务中的订单才能标记完成");
        }
        order.setOrderStatus(Constants.ORDER_PENDING_REVIEW);
        order.setFinishTime(LocalDateTime.now());
        ordersMapper.updateById(order);
        return merchantDataSupport.toMerchantOrderDetailVO(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantOrderDetailVO cancel(Long id, MerchantOrderCancelDTO dto) {
        Orders order = merchantDataSupport.requireOrderOwned(merchantDataSupport.currentMerchantId(), id);
        if (!Constants.ORDER_PENDING_ACCEPT.equals(order.getOrderStatus())) {
            throw new BusinessException("只有待接单订单才能取消");
        }
        order.setOrderStatus(Constants.ORDER_CANCELED);
        order.setCancelTime(LocalDateTime.now());
        if (StringUtils.isNotBlank(dto.getReason())) {
            order.setRemark(StringUtils.defaultIfBlank(order.getRemark(), "") + "\n商家取消原因：" + dto.getReason().trim());
        }
        ordersMapper.updateById(order);
        return merchantDataSupport.toMerchantOrderDetailVO(order);
    }

    private boolean inDateRange(LocalDateTime time, LocalDate startDate, LocalDate endDate) {
        if (time == null) {
            return false;
        }
        LocalDate date = time.toLocalDate();
        if (startDate != null && date.isBefore(startDate)) {
            return false;
        }
        return endDate == null || !date.isAfter(endDate);
    }

    private <T> List<T> paginate(List<T> source, long page, long size) {
        if (source.isEmpty()) {
            return Collections.emptyList();
        }
        long safePage = Math.max(page, 1);
        long safeSize = size <= 0 ? source.size() : size;
        int from = (int) Math.min((safePage - 1) * safeSize, source.size());
        int to = (int) Math.min(from + safeSize, source.size());
        if (from >= to) {
            return Collections.emptyList();
        }
        return source.subList(from, to);
    }
}
