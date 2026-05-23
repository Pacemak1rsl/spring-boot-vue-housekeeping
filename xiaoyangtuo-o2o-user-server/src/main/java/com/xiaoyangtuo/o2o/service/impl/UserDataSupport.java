package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.OrderOption;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.PaymentRecord;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.entity.ServiceCategory;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.entity.UserAddress;
import com.xiaoyangtuo.o2o.entity.UserCoupon;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.OrderOptionMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.PaymentRecordMapper;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceCategoryMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.mapper.UserAddressMapper;
import com.xiaoyangtuo.o2o.mapper.UserCouponMapper;
import com.xiaoyangtuo.o2o.mapper.UserMapper;
import com.xiaoyangtuo.o2o.security.LoginUserContext;
import com.xiaoyangtuo.o2o.vo.AddressVO;
import com.xiaoyangtuo.o2o.vo.CategoryVO;
import com.xiaoyangtuo.o2o.vo.CouponVO;
import com.xiaoyangtuo.o2o.vo.OrderDetailVO;
import com.xiaoyangtuo.o2o.vo.OrderListVO;
import com.xiaoyangtuo.o2o.vo.ReviewVO;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;
import com.xiaoyangtuo.o2o.vo.UserProfileVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class UserDataSupport {

    private final UserMapper userMapper;
    private final UserAddressMapper userAddressMapper;
    private final ShopMapper shopMapper;
    private final MerchantMapper merchantMapper;
    private final ServiceItemMapper serviceItemMapper;
    private final ServiceCategoryMapper serviceCategoryMapper;
    private final ReviewMapper reviewMapper;
    private final PaymentRecordMapper paymentRecordMapper;
    private final OrderOptionMapper orderOptionMapper;
    private final OrdersMapper ordersMapper;
    private final UserCouponMapper userCouponMapper;
    private final CouponMapper couponMapper;

    public UserDataSupport(UserMapper userMapper,
                           UserAddressMapper userAddressMapper,
                           ShopMapper shopMapper,
                           MerchantMapper merchantMapper,
                           ServiceItemMapper serviceItemMapper,
                           ServiceCategoryMapper serviceCategoryMapper,
                           ReviewMapper reviewMapper,
                           PaymentRecordMapper paymentRecordMapper,
                           OrderOptionMapper orderOptionMapper,
                           OrdersMapper ordersMapper,
                           UserCouponMapper userCouponMapper,
                           CouponMapper couponMapper) {
        this.userMapper = userMapper;
        this.userAddressMapper = userAddressMapper;
        this.shopMapper = shopMapper;
        this.merchantMapper = merchantMapper;
        this.serviceItemMapper = serviceItemMapper;
        this.serviceCategoryMapper = serviceCategoryMapper;
        this.reviewMapper = reviewMapper;
        this.paymentRecordMapper = paymentRecordMapper;
        this.orderOptionMapper = orderOptionMapper;
        this.ordersMapper = ordersMapper;
        this.userCouponMapper = userCouponMapper;
        this.couponMapper = couponMapper;
    }

    public Long currentUserId() {
        Long userId = LoginUserContext.getUserId();
        if (userId == null) {
            throw new BusinessException(401, "请先登录");
        }
        return userId;
    }

    public User requireCurrentUser() {
        return requireUser(currentUserId());
    }

    public User requireUser(Long userId) {
        User user = userMapper.selectById(userId);
        if (user == null || Integer.valueOf(1).equals(user.getDeleted())) {
            throw new BusinessException("用户不存在");
        }
        return user;
    }

    public UserAddress requireAddress(Long addressId) {
        UserAddress address = userAddressMapper.selectById(addressId);
        if (address == null || Integer.valueOf(1).equals(address.getDeleted())) {
            throw new BusinessException("地址不存在");
        }
        return address;
    }

    public Merchant requireMerchant(Long merchantId) {
        Merchant merchant = merchantMapper.selectById(merchantId);
        if (merchant == null || Integer.valueOf(1).equals(merchant.getDeleted())) {
            throw new BusinessException("商家不存在");
        }
        return merchant;
    }

    public Shop requireShop(Long shopId) {
        Shop shop = shopMapper.selectById(shopId);
        if (shop == null || Integer.valueOf(1).equals(shop.getDeleted())) {
            throw new BusinessException("店铺不存在");
        }
        return shop;
    }

    public ServiceItem requireService(Long serviceId) {
        ServiceItem serviceItem = serviceItemMapper.selectById(serviceId);
        if (serviceItem == null || Integer.valueOf(1).equals(serviceItem.getDeleted())) {
            throw new BusinessException("服务不存在");
        }
        return serviceItem;
    }

    public ServiceCategory getCategory(Long categoryId) {
        return serviceCategoryMapper.selectById(categoryId);
    }

    public UserProfileVO toUserProfile(User user) {
        UserProfileVO vo = new UserProfileVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setPhone(user.getPhone());
        vo.setAvatar(user.getAvatar());
        vo.setGender(user.getGender());
        vo.setStatus(user.getStatus());
        vo.setOrderCount(ordersMapper.selectCount(new LambdaQueryWrapper<Orders>().eq(Orders::getUserId, user.getId())));
        vo.setCouponCount(userCouponMapper.selectCount(new LambdaQueryWrapper<UserCoupon>().eq(UserCoupon::getUserId, user.getId())));
        vo.setReviewCount(reviewMapper.selectCount(new LambdaQueryWrapper<Review>().eq(Review::getUserId, user.getId())));
        return vo;
    }

    public void validateServiceAvailableForUser(ServiceItem serviceItem, Shop shop, Merchant merchant) {
        if (!Constants.SERVICE_REVIEW_APPROVED.equals(serviceItem.getReviewStatus())) {
            throw new BusinessException("当前服务未审核通过");
        }
        if (!Constants.SERVICE_SALE_ONLINE.equals(serviceItem.getSaleStatus())) {
            throw new BusinessException("当前服务已下架");
        }
        if (!Constants.SHOP_STATUS_OPEN.equals(shop.getStatus())) {
            throw new BusinessException("店铺当前暂停营业");
        }
        if (!Constants.MERCHANT_STATUS_NORMAL.equals(merchant.getStatus())) {
            throw new BusinessException("商家当前不可接单");
        }
    }

    public AddressVO toAddressVO(UserAddress entity) {
        AddressVO vo = new AddressVO();
        vo.setId(entity.getId());
        vo.setContactName(entity.getContactName());
        vo.setContactPhone(entity.getContactPhone());
        vo.setArea(entity.getArea());
        vo.setDetail(entity.getDetail());
        vo.setDoorNo(entity.getDoorNo());
        vo.setLongitude(entity.getLongitude());
        vo.setLatitude(entity.getLatitude());
        vo.setIsDefault(Integer.valueOf(1).equals(entity.getIsDefault()));
        vo.setFullAddress(joinAddress(entity.getArea(), entity.getDetail(), entity.getDoorNo()));
        return vo;
    }

    public CategoryVO toCategoryVO(ServiceCategory entity) {
        CategoryVO vo = new CategoryVO();
        vo.setId(entity.getId());
        vo.setName(entity.getName());
        vo.setCode(entity.getCode());
        vo.setIcon(entity.getIcon());
        vo.setImage(entity.getImage());
        vo.setDescription(entity.getDescription());
        vo.setSort(entity.getSort());
        return vo;
    }

    public ServiceListVO toServiceListVO(ServiceItem serviceItem) {
        ServiceListVO vo = new ServiceListVO();
        Shop shop = shopMapper.selectById(serviceItem.getShopId());
        vo.setId(serviceItem.getId());
        vo.setName(serviceItem.getName());
        vo.setCategoryName(serviceItem.getCategoryName());
        vo.setCategoryType(serviceItem.getCategoryType());
        vo.setCoverImage(serviceItem.getCoverImage());
        vo.setPrice(serviceItem.getPrice());
        vo.setOriginalPrice(serviceItem.getOriginalPrice());
        vo.setScore(serviceItem.getScore());
        vo.setSales(serviceItem.getSales());
        vo.setDistance(serviceItem.getDistance());
        vo.setShopName(shop == null ? "" : shop.getShopName());
        vo.setDescription(serviceItem.getDescription());
        vo.setTags(splitCsv(serviceItem.getTags()));
        return vo;
    }

    public Map<String, Object> toServiceInfoMap(ServiceItem serviceItem, Shop shop, Merchant merchant) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", serviceItem.getId());
        map.put("serviceId", serviceItem.getId());
        map.put("serviceName", serviceItem.getName());
        map.put("name", serviceItem.getName());
        map.put("categoryId", serviceItem.getCategoryId());
        map.put("categoryName", serviceItem.getCategoryName());
        map.put("categoryType", serviceItem.getCategoryType());
        map.put("coverImage", serviceItem.getCoverImage());
        map.put("price", serviceItem.getPrice());
        map.put("originalPrice", serviceItem.getOriginalPrice());
        map.put("duration", serviceItem.getDuration());
        map.put("serviceArea", serviceItem.getServiceArea());
        map.put("description", serviceItem.getDescription());
        map.put("detail", serviceItem.getDetail());
        map.put("tags", splitCsv(serviceItem.getTags()));
        map.put("score", serviceItem.getScore());
        map.put("sales", serviceItem.getSales());
        map.put("distance", serviceItem.getDistance());
        map.put("merchantId", merchant.getId());
        map.put("merchantName", merchant.getMerchantName());
        map.put("shopId", shop.getId());
        map.put("shop", toShopSummaryMap(shop, merchant));
        map.put("reviewCount", reviewMapper.selectCount(new LambdaQueryWrapper<Review>()
                .eq(Review::getServiceId, serviceItem.getId())
                .eq(Review::getStatus, "normal")));
        map.put("couponText", buildCouponText(serviceItem));
        map.put("processList", buildProcessList(serviceItem.getCategoryType()));
        map.put("guaranteeList", List.of(
                "认证商家与服务人员双重审核",
                "价格透明，先报价后服务",
                "异常情况可申请平台介入",
                "订单服务全程可追踪"
        ));
        map.put("noticeList", buildNoticeList(serviceItem.getCategoryType()));
        return map;
    }

    public Map<String, Object> toShopSummaryMap(Shop shop, Merchant merchant) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", shop.getId());
        map.put("merchantId", shop.getMerchantId());
        map.put("shopName", shop.getShopName());
        map.put("logo", shop.getLogo());
        map.put("cover", shop.getCover());
        map.put("coverImage", shop.getCover());
        map.put("description", shop.getDescription());
        map.put("phone", shop.getPhone());
        map.put("address", shop.getAddress());
        map.put("longitude", shop.getLongitude());
        map.put("latitude", shop.getLatitude());
        map.put("serviceArea", shop.getServiceArea());
        map.put("businessHours", shop.getBusinessHours());
        map.put("mainServices", splitCsv(shop.getMainServices()));
        map.put("score", shop.getScore());
        map.put("status", shop.getStatus());
        map.put("merchantName", merchant == null ? null : merchant.getMerchantName());
        map.put("contactName", merchant == null ? null : merchant.getContactName());
        map.put("contactPhone", merchant == null ? null : merchant.getPhone());
        return map;
    }

    public List<ReviewVO> serviceReviews(Long serviceId) {
        return reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                        .eq(Review::getServiceId, serviceId)
                        .eq(Review::getStatus, "normal")
                        .orderByDesc(Review::getCreateTime))
                .stream()
                .map(this::toReviewVO)
                .toList();
    }

    public List<ServiceItem> listVisibleServices() {
        List<ServiceItem> services = serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                .eq(ServiceItem::getReviewStatus, "approved")
                .eq(ServiceItem::getSaleStatus, "online"));

        List<ServiceItem> result = new ArrayList<>();
        for (ServiceItem service : services) {
            Shop shop = shopMapper.selectById(service.getShopId());
            Merchant merchant = merchantMapper.selectById(service.getMerchantId());
            if (shop == null || merchant == null) {
                continue;
            }
            if ("open".equals(shop.getStatus()) && "normal".equals(merchant.getStatus())) {
                result.add(service);
            }
        }
        return result;
    }

    public List<ReviewVO> shopReviews(Long shopId) {
        return reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                        .eq(Review::getShopId, shopId)
                        .eq(Review::getStatus, "normal")
                        .orderByDesc(Review::getCreateTime))
                .stream()
                .map(this::toReviewVO)
                .toList();
    }

    public ReviewVO toReviewVO(Review entity) {
        ReviewVO vo = new ReviewVO();
        vo.setId(entity.getId());
        vo.setOrderId(entity.getOrderId());
        vo.setOrderNo(entity.getOrderNo());
        vo.setServiceId(entity.getServiceId());
        vo.setServiceName(entity.getServiceName());
        vo.setShopId(entity.getShopId());
        Shop shop = shopMapper.selectById(entity.getShopId());
        vo.setShopName(shop == null ? "" : shop.getShopName());
        vo.setUserName(Integer.valueOf(1).equals(entity.getAnonymous()) ? "匿名用户" : entity.getUserName());
        vo.setScore(entity.getScore());
        vo.setAttitudeScore(entity.getAttitudeScore());
        vo.setQualityScore(entity.getQualityScore());
        vo.setPunctualScore(entity.getPunctualScore());
        vo.setContent(entity.getContent());
        vo.setAnonymous(Integer.valueOf(1).equals(entity.getAnonymous()));
        vo.setReply(entity.getReply());
        vo.setReplyTime(entity.getReplyTime());
        vo.setStatus(entity.getStatus());
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }

    public CouponVO toCouponVO(Coupon coupon, UserCoupon userCoupon) {
        CouponVO vo = new CouponVO();
        vo.setId(coupon.getId());
        vo.setUserCouponId(userCoupon == null ? null : userCoupon.getId());
        vo.setName(coupon.getName());
        vo.setAmount(coupon.getAmount());
        vo.setConditionAmount(coupon.getConditionAmount());
        vo.setApplyCategory(coupon.getApplyCategory());
        vo.setApplyServiceIds(coupon.getApplyServiceIds());
        vo.setStartTime(coupon.getStartTime());
        vo.setEndTime(coupon.getEndTime());
        vo.setTotalCount(coupon.getTotalCount());
        vo.setReceivedCount(coupon.getReceivedCount());
        vo.setUsedCount(coupon.getUsedCount());
        vo.setStatus(userCoupon == null ? coupon.getStatus() : computeUserCouponStatus(coupon, userCoupon));
        vo.setCreatorType(coupon.getCreatorType());
        vo.setDisplayLabel("满" + stripZero(coupon.getConditionAmount()) + "减" + stripZero(coupon.getAmount()));
        return vo;
    }

    public String computeUserCouponStatus(Coupon coupon, UserCoupon userCoupon) {
        if (coupon == null || userCoupon == null) {
            return Constants.COUPON_EXPIRED;
        }
        if (coupon.getEndTime() != null && coupon.getEndTime().isBefore(LocalDateTime.now())) {
            return Constants.COUPON_EXPIRED;
        }
        return userCoupon.getStatus();
    }

    public boolean couponMatchesService(Coupon coupon, ServiceItem serviceItem, BigDecimal amount) {
        if (coupon == null || serviceItem == null) {
            return false;
        }
        if (!"enabled".equals(coupon.getStatus())) {
            return false;
        }
        LocalDateTime now = LocalDateTime.now();
        if (coupon.getStartTime() != null && coupon.getStartTime().isAfter(now)) {
            return false;
        }
        if (coupon.getEndTime() != null && coupon.getEndTime().isBefore(now)) {
            return false;
        }
        if (amount != null && coupon.getConditionAmount() != null && amount.compareTo(coupon.getConditionAmount()) < 0) {
            return false;
        }
        if ("all".equals(coupon.getApplyCategory())) {
            return true;
        }
        if (StringUtils.isNotBlank(coupon.getApplyCategory())
                && !StringUtils.equals(coupon.getApplyCategory(), serviceItem.getCategoryType())) {
            return false;
        }
        List<String> applyServiceIds = splitCsv(coupon.getApplyServiceIds());
        return applyServiceIds.isEmpty() || applyServiceIds.contains(String.valueOf(serviceItem.getId()));
    }

    public String orderStatusLabel(String status) {
        return switch (status) {
            case "pending_payment" -> "待支付";
            case "pending_accept" -> "待接单";
            case "in_service" -> "服务中";
            case "pending_review" -> "待评价";
            case "reviewed" -> "已评价";
            case "canceled" -> "已取消";
            case "refunding" -> "退款中";
            case "refunded" -> "已退款";
            default -> status;
        };
    }

    public List<Map<String, Object>> buildTimeline(Orders order, Review review) {
        List<Map<String, Object>> timeline = new ArrayList<>();
        timeline.add(timelineItem("订单已提交", order.getCreateTime(), "用户已提交预约信息"));
        if (order.getPayTime() != null) {
            timeline.add(timelineItem("支付成功", order.getPayTime(), "订单已完成支付，等待商家接单"));
        }
        if (order.getAcceptTime() != null) {
            timeline.add(timelineItem("商家已接单", order.getAcceptTime(), "商家已确认服务安排"));
        }
        if (order.getFinishTime() != null) {
            timeline.add(timelineItem("服务已完成", order.getFinishTime(), "服务已完成，等待用户评价"));
        }
        if (review != null) {
            timeline.add(timelineItem("用户已评价", review.getCreateTime(), "感谢你的评价反馈"));
        }
        if (order.getCancelTime() != null) {
            timeline.add(timelineItem("订单已取消", order.getCancelTime(), "订单已取消"));
        }
        return timeline;
    }

    public OrderListVO toOrderListVO(Orders order) {
        OrderListVO vo = new OrderListVO();
        ServiceItem serviceItem = serviceItemMapper.selectById(order.getServiceId());
        Shop shop = shopMapper.selectById(order.getShopId());
        Review review = reviewMapper.selectOne(new LambdaQueryWrapper<Review>()
                .eq(Review::getOrderId, order.getId())
                .last("limit 1"));

        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setServiceId(order.getServiceId());
        vo.setServiceName(order.getServiceName());
        vo.setCategoryType(serviceItem == null ? null : serviceItem.getCategoryType());
        vo.setCategoryName(serviceItem == null ? null : serviceItem.getCategoryName());
        vo.setShopId(order.getShopId());
        vo.setShopName(shop == null ? "" : shop.getShopName());
        vo.setCoverImage(order.getServiceImage());
        vo.setContactName(order.getUserName());
        vo.setContactPhone(order.getUserPhone());
        vo.setServiceAddress(order.getServiceAddress());
        vo.setAppointmentTime(order.getAppointmentTime());
        vo.setAmount(order.getAmount());
        vo.setCouponAmount(order.getCouponAmount());
        vo.setPayAmount(order.getPayAmount());
        vo.setPayType(order.getPayType());
        vo.setStatus(order.getOrderStatus());
        vo.setStatusLabel(orderStatusLabel(order.getOrderStatus()));
        vo.setCreateTime(order.getCreateTime());
        vo.setPayTime(order.getPayTime());
        vo.setAcceptTime(order.getAcceptTime());
        vo.setFinishTime(order.getFinishTime());
        vo.setCancelTime(order.getCancelTime());
        vo.setTimeline(buildTimeline(order, review));
        return vo;
    }

    public OrderDetailVO toOrderDetailVO(Orders order) {
        OrderDetailVO vo = new OrderDetailVO();
        ServiceItem serviceItem = serviceItemMapper.selectById(order.getServiceId());
        Shop shop = shopMapper.selectById(order.getShopId());
        Merchant merchant = shop == null ? null : merchantMapper.selectById(shop.getMerchantId());
        PaymentRecord paymentRecord = paymentRecordMapper.selectOne(new LambdaQueryWrapper<PaymentRecord>()
                .eq(PaymentRecord::getOrderId, order.getId())
                .last("limit 1"));
        Review review = reviewMapper.selectOne(new LambdaQueryWrapper<Review>()
                .eq(Review::getOrderId, order.getId())
                .last("limit 1"));

        Map<String, Object> orderInfo = new LinkedHashMap<>();
        orderInfo.put("id", order.getId());
        orderInfo.put("orderNo", order.getOrderNo());
        orderInfo.put("serviceId", order.getServiceId());
        orderInfo.put("serviceName", order.getServiceName());
        orderInfo.put("serviceImage", order.getServiceImage());
        orderInfo.put("serviceCategory", order.getServiceCategory());
        orderInfo.put("categoryType", serviceItem == null ? null : serviceItem.getCategoryType());
        orderInfo.put("categoryName", serviceItem == null ? null : serviceItem.getCategoryName());
        orderInfo.put("shopId", order.getShopId());
        orderInfo.put("shopName", shop == null ? "" : shop.getShopName());
        orderInfo.put("merchantId", order.getMerchantId());
        orderInfo.put("merchantName", merchant == null ? "" : merchant.getMerchantName());
        orderInfo.put("userName", order.getUserName());
        orderInfo.put("userPhone", order.getUserPhone());
        orderInfo.put("serviceAddress", order.getServiceAddress());
        orderInfo.put("longitude", order.getLongitude());
        orderInfo.put("latitude", order.getLatitude());
        orderInfo.put("appointmentTime", order.getAppointmentTime());
        orderInfo.put("remark", order.getRemark());
        orderInfo.put("amount", order.getAmount());
        orderInfo.put("couponAmount", order.getCouponAmount());
        orderInfo.put("platformDiscount", order.getPlatformDiscount());
        orderInfo.put("discountAmount", order.getCouponAmount().add(order.getPlatformDiscount()));
        orderInfo.put("payAmount", order.getPayAmount());
        orderInfo.put("payType", order.getPayType());
        orderInfo.put("payStatus", order.getPayStatus());
        orderInfo.put("status", order.getOrderStatus());
        orderInfo.put("orderStatus", order.getOrderStatus());
        orderInfo.put("statusLabel", orderStatusLabel(order.getOrderStatus()));
        orderInfo.put("createTime", order.getCreateTime());
        orderInfo.put("payTime", order.getPayTime());
        orderInfo.put("acceptTime", order.getAcceptTime());
        orderInfo.put("finishTime", order.getFinishTime());
        orderInfo.put("cancelTime", order.getCancelTime());
        vo.setOrderInfo(orderInfo);

        List<Map<String, Object>> serviceOptions = orderOptionMapper.selectList(new LambdaQueryWrapper<OrderOption>()
                        .eq(OrderOption::getOrderId, order.getId())
                        .orderByAsc(OrderOption::getId))
                .stream()
                .map(item -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("optionKey", item.getOptionKey());
                    map.put("optionLabel", item.getOptionLabel());
                    map.put("optionValue", item.getOptionValue());
                    return map;
                })
                .toList();
        vo.setServiceOptions(serviceOptions);

        Map<String, Object> paymentInfo = new LinkedHashMap<>();
        if (paymentRecord != null) {
            paymentInfo.put("payNo", paymentRecord.getPayNo());
            paymentInfo.put("payType", paymentRecord.getPayType());
            paymentInfo.put("payAmount", paymentRecord.getPayAmount());
            paymentInfo.put("payStatus", paymentRecord.getPayStatus());
            paymentInfo.put("transactionId", paymentRecord.getTransactionId());
            paymentInfo.put("payTime", paymentRecord.getPayTime());
        }
        vo.setPaymentInfo(paymentInfo);
        vo.setReview(review == null ? null : toReviewVO(review));
        vo.setTimeline(buildTimeline(order, review));
        return vo;
    }

    public void refreshServiceScore(Long serviceId) {
        List<Review> reviews = reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                .eq(Review::getServiceId, serviceId)
                .eq(Review::getStatus, "normal"));
        if (reviews.isEmpty()) {
            return;
        }
        BigDecimal average = BigDecimal.valueOf(reviews.stream().mapToInt(Review::getScore).average().orElse(5.0))
                .setScale(1, RoundingMode.HALF_UP);
        ServiceItem serviceItem = serviceItemMapper.selectById(serviceId);
        if (serviceItem != null) {
            serviceItem.setScore(average);
            serviceItemMapper.updateById(serviceItem);
        }
    }

    public void refreshShopScore(Long shopId) {
        List<Review> reviews = reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                .eq(Review::getShopId, shopId)
                .eq(Review::getStatus, "normal"));
        if (reviews.isEmpty()) {
            return;
        }
        BigDecimal average = BigDecimal.valueOf(reviews.stream().mapToInt(Review::getScore).average().orElse(5.0))
                .setScale(1, RoundingMode.HALF_UP);
        Shop shop = shopMapper.selectById(shopId);
        if (shop != null) {
            shop.setScore(average);
            shopMapper.updateById(shop);
        }
    }

    public List<String> splitCsv(String raw) {
        if (StringUtils.isBlank(raw)) {
            return Collections.emptyList();
        }
        return Arrays.stream(raw.split(","))
                .map(String::trim)
                .filter(StringUtils::isNotBlank)
                .toList();
    }

    public String joinAddress(String area, String detail, String doorNo) {
        List<String> parts = Stream.of(area, detail, doorNo)
                .filter(StringUtils::isNotBlank)
                .map(String::trim)
                .toList();

        List<String> deduped = new ArrayList<>();
        for (String part : parts) {
            if (deduped.stream().noneMatch(existing -> StringUtils.equals(existing, part))) {
                deduped.add(part);
            }
        }
        return String.join(" ", deduped);
    }

    private Map<String, Object> timelineItem(String label, LocalDateTime time, String desc) {
        Map<String, Object> item = new LinkedHashMap<>();
        item.put("label", label);
        item.put("time", time);
        item.put("desc", desc);
        return item;
    }

    private String buildCouponText(ServiceItem serviceItem) {
        List<Coupon> coupons = couponMapper.selectList(new LambdaQueryWrapper<Coupon>()
                .eq(Coupon::getStatus, "enabled"));
        return coupons.stream()
                .filter(coupon -> couponMatchesService(coupon, serviceItem, serviceItem.getPrice()))
                .findFirst()
                .map(coupon -> "满" + stripZero(coupon.getConditionAmount()) + "减" + stripZero(coupon.getAmount()))
                .orElse("下单可享平台补贴");
    }

    private String stripZero(BigDecimal value) {
        if (value == null) {
            return "0";
        }
        return value.stripTrailingZeros().toPlainString();
    }

    private List<String> buildProcessList(String categoryType) {
        return switch (categoryType) {
            case "cleaning" -> List.of("提交预约信息", "服务人员按时上门", "分区完成清洁", "在线确认服务完成");
            case "appliance_cleaning" -> List.of("确认家电类型", "工程师上门检测", "拆洗除菌处理", "回传服务记录");
            case "repair" -> List.of("提交故障描述", "电话确认问题", "上门检测维修", "服务验收");
            case "moving" -> List.of("确认搬运清单", "上门打包评估", "车辆运输搬运", "签收回访");
            case "maternity" -> List.of("顾问沟通需求", "匹配服务人员", "上门试工确认", "长期跟踪回访");
            case "pipe" -> List.of("工程师接单", "判断堵塞程度", "设备疏通处理", "现场清理");
            case "installation" -> List.of("确认安装清单", "师傅携带工具", "安装调试", "验收清理");
            case "elderly_care" -> List.of("沟通老人情况", "安排合适陪护", "按计划服务", "同步服务记录");
            default -> List.of("提交预约", "上门服务", "确认完成");
        };
    }

    private List<String> buildNoticeList(String categoryType) {
        return switch (categoryType) {
            case "cleaning" -> List.of("贵重物品建议自行保管", "如需擦玻璃请提前备注");
            case "appliance_cleaning" -> List.of("预约前请确认家电型号", "请预留操作空间");
            case "repair" -> List.of("请尽量描述故障现象", "夜间加急可能有额外费用");
            case "moving" -> List.of("大型家电请提前备注", "无电梯楼层需提前说明");
            case "maternity" -> List.of("建议提前 1-2 周预约", "服务周期不同价格会有浮动");
            case "pipe" -> List.of("夜间上门可能加收费用", "严重堵塞请在备注中说明");
            case "installation" -> List.of("请确认配件齐全", "如需墙面打孔请提前沟通");
            case "elderly_care" -> List.of("首次预约建议填写详细需求", "陪同就医请备注医院信息");
            default -> List.of("下单后会有客服联系确认");
        };
    }
}
