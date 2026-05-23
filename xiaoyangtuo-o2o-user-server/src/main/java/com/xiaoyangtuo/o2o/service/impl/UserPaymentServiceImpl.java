package com.xiaoyangtuo.o2o.service.impl;

import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.PayOrderDTO;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.entity.FinanceRecord;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.PaymentRecord;
import com.xiaoyangtuo.o2o.entity.UserCoupon;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.mapper.FinanceRecordMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.PaymentRecordMapper;
import com.xiaoyangtuo.o2o.mapper.UserCouponMapper;
import com.xiaoyangtuo.o2o.service.UserPaymentService;
import com.xiaoyangtuo.o2o.util.OrderNoUtil;
import com.xiaoyangtuo.o2o.vo.OrderDetailVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class UserPaymentServiceImpl implements UserPaymentService {

    private final OrdersMapper ordersMapper;
    private final PaymentRecordMapper paymentRecordMapper;
    private final UserCouponMapper userCouponMapper;
    private final CouponMapper couponMapper;
    private final FinanceRecordMapper financeRecordMapper;
    private final UserDataSupport userDataSupport;

    public UserPaymentServiceImpl(OrdersMapper ordersMapper,
                                  PaymentRecordMapper paymentRecordMapper,
                                  UserCouponMapper userCouponMapper,
                                  CouponMapper couponMapper,
                                  FinanceRecordMapper financeRecordMapper,
                                  UserDataSupport userDataSupport) {
        this.ordersMapper = ordersMapper;
        this.paymentRecordMapper = paymentRecordMapper;
        this.userCouponMapper = userCouponMapper;
        this.couponMapper = couponMapper;
        this.financeRecordMapper = financeRecordMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderDetailVO pay(Long orderId, PayOrderDTO dto) {
        Orders order = requirePayableOrder(orderId);
        LocalDateTime now = LocalDateTime.now();

        PaymentRecord record = new PaymentRecord();
        record.setOrderId(order.getId());
        record.setOrderNo(order.getOrderNo());
        record.setUserId(order.getUserId());
        record.setMerchantId(order.getMerchantId());
        record.setPayNo(OrderNoUtil.generatePayNo());
        record.setPayType(dto.getPayType());
        record.setPayAmount(order.getPayAmount());
        record.setPayStatus("paid");
        record.setTransactionId("MOCK-" + dto.getPayType().toUpperCase() + "-" + order.getId());
        record.setPayTime(now);
        record.setDeleted(0);
        paymentRecordMapper.insert(record);

        order.setPayType(dto.getPayType());
        order.setPayStatus(Constants.PAY_PAID);
        order.setOrderStatus(Constants.ORDER_PENDING_ACCEPT);
        order.setPayTime(now);
        order.setUpdateTime(now);
        ordersMapper.updateById(order);

        if (order.getUserCouponId() != null) {
            UserCoupon userCoupon = userCouponMapper.selectById(order.getUserCouponId());
            if (userCoupon != null) {
                userCoupon.setStatus(Constants.COUPON_USED);
                userCoupon.setUseTime(now);
                userCoupon.setOrderId(order.getId());
                userCouponMapper.updateById(userCoupon);

                Coupon coupon = couponMapper.selectById(userCoupon.getCouponId());
                if (coupon != null) {
                    coupon.setUsedCount(coupon.getUsedCount() + 1);
                    couponMapper.updateById(coupon);
                }
            }
        }

        FinanceRecord financeRecord = new FinanceRecord();
        financeRecord.setOrderId(order.getId());
        financeRecord.setOrderNo(order.getOrderNo());
        financeRecord.setUserId(order.getUserId());
        financeRecord.setMerchantId(order.getMerchantId());
        financeRecord.setShopId(order.getShopId());
        financeRecord.setServiceName(order.getServiceName());
        financeRecord.setPayAmount(order.getPayAmount());
        financeRecord.setCouponAmount(order.getCouponAmount());
        financeRecord.setPlatformDiscount(order.getPlatformDiscount());
        financeRecord.setActualAmount(order.getPayAmount());
        BigDecimal platformFee = order.getPayAmount()
                .multiply(Constants.DEFAULT_PLATFORM_FEE_RATE)
                .setScale(2, RoundingMode.HALF_UP);
        financeRecord.setPlatformFee(platformFee);
        financeRecord.setMerchantAmount(order.getPayAmount().subtract(platformFee));
        financeRecord.setPayType(dto.getPayType());
        financeRecord.setFinanceType("payment");
        financeRecord.setStatus("success");
        financeRecord.setDeleted(0);
        financeRecordMapper.insert(financeRecord);

        return userDataSupport.toOrderDetailVO(order);
    }

    @Override
    public Map<String, Object> createWechatPayOrder(Long orderId) {
        Orders order = requireOwnedOrder(orderId);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("orderId", order.getId());
        result.put("payNo", "MOCK-WECHAT-" + order.getId());
        result.put("qrCodeText", "微信支付演示二维码：" + order.getOrderNo());
        result.put("amount", order.getPayAmount());
        return result;
    }

    @Override
    public Map<String, Object> queryWechatPayStatus(Long orderId) {
        Orders order = requireOwnedOrder(orderId);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("orderId", order.getId());
        result.put("payStatus", order.getPayStatus());
        result.put("paid", Constants.PAY_PAID.equals(order.getPayStatus()));
        return result;
    }

    private Orders requirePayableOrder(Long orderId) {
        Orders order = requireOwnedOrder(orderId);
        if (!Constants.ORDER_PENDING_PAYMENT.equals(order.getOrderStatus())
                || !Constants.PAY_UNPAID.equals(order.getPayStatus())) {
            throw new BusinessException("当前订单不能重复支付");
        }
        return order;
    }

    private Orders requireOwnedOrder(Long orderId) {
        Orders order = ordersMapper.selectById(orderId);
        if (order == null || order.getDeleted() == 1 || !userDataSupport.currentUserId().equals(order.getUserId())) {
            throw new BusinessException("订单不存在或无权操作");
        }
        return order;
    }
}
