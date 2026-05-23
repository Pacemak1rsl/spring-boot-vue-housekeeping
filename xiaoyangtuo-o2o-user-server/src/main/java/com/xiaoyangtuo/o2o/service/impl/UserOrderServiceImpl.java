package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.OrderCreateDTO;
import com.xiaoyangtuo.o2o.dto.OrderOptionDTO;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.OrderOption;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.entity.UserAddress;
import com.xiaoyangtuo.o2o.entity.UserCoupon;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.mapper.OrderOptionMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.UserAddressMapper;
import com.xiaoyangtuo.o2o.mapper.UserCouponMapper;
import com.xiaoyangtuo.o2o.service.UserOrderService;
import com.xiaoyangtuo.o2o.util.OrderNoUtil;
import com.xiaoyangtuo.o2o.vo.OrderDetailVO;
import com.xiaoyangtuo.o2o.vo.OrderListVO;
import com.xiaoyangtuo.o2o.vo.OrderTrackVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserOrderServiceImpl implements UserOrderService {

    private final OrdersMapper ordersMapper;
    private final OrderOptionMapper orderOptionMapper;
    private final UserAddressMapper userAddressMapper;
    private final UserCouponMapper userCouponMapper;
    private final CouponMapper couponMapper;
    private final UserDataSupport userDataSupport;

    public UserOrderServiceImpl(OrdersMapper ordersMapper,
                                OrderOptionMapper orderOptionMapper,
                                UserAddressMapper userAddressMapper,
                                UserCouponMapper userCouponMapper,
                                CouponMapper couponMapper,
                                UserDataSupport userDataSupport) {
        this.ordersMapper = ordersMapper;
        this.orderOptionMapper = orderOptionMapper;
        this.userAddressMapper = userAddressMapper;
        this.userCouponMapper = userCouponMapper;
        this.couponMapper = couponMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> create(OrderCreateDTO dto) {
        Long userId = userDataSupport.currentUserId();
        User user = userDataSupport.requireUser(userId);
        ServiceItem serviceItem = userDataSupport.requireService(dto.getServiceId());
        Shop shop = userDataSupport.requireShop(serviceItem.getShopId());
        Merchant merchant = userDataSupport.requireMerchant(serviceItem.getMerchantId());
        userDataSupport.validateServiceAvailableForUser(serviceItem, shop, merchant);

        UserAddress address = userAddressMapper.selectById(dto.getAddressId());
        if (address == null || Integer.valueOf(1).equals(address.getDeleted()) || !userId.equals(address.getUserId())) {
            throw new BusinessException("地址不存在或无权操作");
        }

        BigDecimal amount = serviceItem.getPrice();
        BigDecimal couponAmount = BigDecimal.ZERO;
        Long userCouponId = null;

        if (dto.getCouponId() != null) {
            UserCoupon userCoupon = userCouponMapper.selectById(dto.getCouponId());
            if (userCoupon == null || Integer.valueOf(1).equals(userCoupon.getDeleted()) || !userId.equals(userCoupon.getUserId())) {
                throw new BusinessException("优惠券不存在或无权使用");
            }
            if (!Constants.COUPON_UNUSED.equals(userCoupon.getStatus())) {
                throw new BusinessException("当前优惠券不可用");
            }

            Coupon coupon = couponMapper.selectById(userCoupon.getCouponId());
            if (!userDataSupport.couponMatchesService(coupon, serviceItem, amount)) {
                throw new BusinessException("优惠券不满足当前订单使用条件");
            }

            couponAmount = coupon.getAmount();
            userCouponId = userCoupon.getId();
        }

        BigDecimal platformDiscount = BigDecimal.ZERO;
        BigDecimal payAmount = amount.subtract(couponAmount).subtract(platformDiscount);
        if (payAmount.compareTo(BigDecimal.ZERO) < 0) {
            payAmount = BigDecimal.ZERO;
        }

        Orders order = new Orders();
        order.setOrderNo(OrderNoUtil.generateOrderNo());
        order.setUserId(userId);
        order.setMerchantId(merchant.getId());
        order.setShopId(shop.getId());
        order.setServiceId(serviceItem.getId());
        order.setServiceName(serviceItem.getName());
        order.setServiceImage(serviceItem.getCoverImage());
        order.setServiceCategory(serviceItem.getCategoryType());
        order.setUserName(user.getUsername());
        order.setUserPhone(user.getPhone());
        order.setServiceAddress(userDataSupport.joinAddress(address.getArea(), address.getDetail(), address.getDoorNo()));
        order.setLongitude(address.getLongitude());
        order.setLatitude(address.getLatitude());
        order.setAppointmentTime(dto.getAppointmentTime());
        order.setRemark(dto.getRemark());
        order.setAmount(amount);
        order.setCouponAmount(couponAmount);
        order.setPlatformDiscount(platformDiscount);
        order.setUserCouponId(userCouponId);
        order.setPayAmount(payAmount);
        order.setPayStatus(Constants.PAY_UNPAID);
        order.setOrderStatus(Constants.ORDER_PENDING_PAYMENT);
        order.setDeleted(0);
        ordersMapper.insert(order);

        if (dto.getServiceOptions() != null) {
            for (OrderOptionDTO option : dto.getServiceOptions()) {
                OrderOption orderOption = new OrderOption();
                orderOption.setOrderId(order.getId());
                orderOption.setOptionKey(option.getOptionKey());
                orderOption.setOptionLabel(option.getOptionLabel());
                orderOption.setOptionValue(option.getOptionValue());
                orderOption.setDeleted(0);
                orderOptionMapper.insert(orderOption);
            }
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("id", order.getId());
        result.put("orderNo", order.getOrderNo());
        return result;
    }

    @Override
    public PageResult<OrderListVO> list(String status, long page, long size) {
        Long userId = userDataSupport.currentUserId();
        List<OrderListVO> records = ordersMapper.selectList(new LambdaQueryWrapper<Orders>()
                        .eq(Orders::getUserId, userId)
                        .orderByDesc(Orders::getCreateTime))
                .stream()
                .filter(item -> status == null || "all".equals(status) || status.equals(item.getOrderStatus()))
                .map(userDataSupport::toOrderListVO)
                .toList();

        long total = records.size();
        int from = Math.max((int) ((page - 1) * size), 0);
        int to = Math.min(from + (int) size, records.size());
        if (from >= to) {
            return PageResult.empty(page, size);
        }
        return PageResult.of(records.subList(from, to), total, page, size);
    }

    @Override
    public OrderDetailVO detail(Long orderId) {
        return userDataSupport.toOrderDetailVO(requireOwnedOrder(orderId));
    }

    @Override
    public OrderTrackVO track(Long orderId) {
        Orders order = requireOwnedOrder(orderId);
        OrderDetailVO detail = userDataSupport.toOrderDetailVO(order);
        OrderTrackVO vo = new OrderTrackVO();
        vo.setOrderId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setStatus(order.getOrderStatus());
        vo.setTimeline(detail.getTimeline());
        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderDetailVO cancel(Long orderId) {
        Orders order = requireOwnedOrder(orderId);
        if (!Constants.ORDER_PENDING_PAYMENT.equals(order.getOrderStatus())
                && !Constants.ORDER_PENDING_ACCEPT.equals(order.getOrderStatus())) {
            throw new BusinessException("当前订单不可取消");
        }

        order.setOrderStatus(Constants.ORDER_CANCELED);
        order.setCancelTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        ordersMapper.updateById(order);
        return userDataSupport.toOrderDetailVO(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderDetailVO refund(Long orderId) {
        Orders order = requireOwnedOrder(orderId);
        if (!List.of(Constants.ORDER_PENDING_ACCEPT, Constants.ORDER_IN_SERVICE).contains(order.getOrderStatus())) {
            throw new BusinessException("当前订单不可申请退款");
        }

        order.setOrderStatus("refunding");
        order.setPayStatus("refunding");
        order.setUpdateTime(LocalDateTime.now());
        ordersMapper.updateById(order);
        return userDataSupport.toOrderDetailVO(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderDetailVO demoAccept(Long orderId) {
        Orders order = requireOwnedOrder(orderId);
        if (!Constants.ORDER_PENDING_ACCEPT.equals(order.getOrderStatus())) {
            throw new BusinessException("当前订单不能演示接单");
        }

        order.setOrderStatus(Constants.ORDER_IN_SERVICE);
        order.setAcceptTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        ordersMapper.updateById(order);
        return userDataSupport.toOrderDetailVO(order);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderDetailVO demoFinish(Long orderId) {
        Orders order = requireOwnedOrder(orderId);
        if (!Constants.ORDER_IN_SERVICE.equals(order.getOrderStatus())) {
            throw new BusinessException("当前订单不能演示完成");
        }

        order.setOrderStatus(Constants.ORDER_PENDING_REVIEW);
        order.setFinishTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());
        ordersMapper.updateById(order);
        return userDataSupport.toOrderDetailVO(order);
    }

    private Orders requireOwnedOrder(Long orderId) {
        Long userId = userDataSupport.currentUserId();
        Orders order = ordersMapper.selectById(orderId);
        if (order == null || Integer.valueOf(1).equals(order.getDeleted()) || !userId.equals(order.getUserId())) {
            throw new BusinessException("订单不存在或无权查看");
        }
        return order;
    }
}
