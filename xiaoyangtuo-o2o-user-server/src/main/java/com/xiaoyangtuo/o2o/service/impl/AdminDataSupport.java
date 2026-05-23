package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.entity.AdminUser;
import com.xiaoyangtuo.o2o.entity.Banner;
import com.xiaoyangtuo.o2o.entity.ChatMessage;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.entity.FinanceRecord;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.MerchantApply;
import com.xiaoyangtuo.o2o.entity.Notice;
import com.xiaoyangtuo.o2o.entity.OperationLog;
import com.xiaoyangtuo.o2o.entity.OrderOption;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.PaymentRecord;
import com.xiaoyangtuo.o2o.entity.RefundRecord;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.entity.ServiceCategory;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.ServiceOptionConfig;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.entity.SystemConfig;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.entity.UserAddress;
import com.xiaoyangtuo.o2o.mapper.AdminUserMapper;
import com.xiaoyangtuo.o2o.mapper.BannerMapper;
import com.xiaoyangtuo.o2o.mapper.ChatMessageMapper;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.mapper.FinanceRecordMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantApplyMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.NoticeMapper;
import com.xiaoyangtuo.o2o.mapper.OperationLogMapper;
import com.xiaoyangtuo.o2o.mapper.OrderOptionMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.PaymentRecordMapper;
import com.xiaoyangtuo.o2o.mapper.RefundRecordMapper;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceCategoryMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceOptionConfigMapper;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.mapper.SystemConfigMapper;
import com.xiaoyangtuo.o2o.mapper.UserAddressMapper;
import com.xiaoyangtuo.o2o.mapper.UserMapper;
import com.xiaoyangtuo.o2o.security.LoginUserContext;
import com.xiaoyangtuo.o2o.vo.AdminAccountVO;
import com.xiaoyangtuo.o2o.vo.AdminBannerVO;
import com.xiaoyangtuo.o2o.vo.AdminCategoryVO;
import com.xiaoyangtuo.o2o.vo.AdminCouponVO;
import com.xiaoyangtuo.o2o.vo.AdminFinanceRecordVO;
import com.xiaoyangtuo.o2o.vo.AdminLogVO;
import com.xiaoyangtuo.o2o.vo.AdminMerchantApplyVO;
import com.xiaoyangtuo.o2o.vo.AdminMerchantVO;
import com.xiaoyangtuo.o2o.vo.AdminNoticeVO;
import com.xiaoyangtuo.o2o.vo.AdminOrderDetailVO;
import com.xiaoyangtuo.o2o.vo.AdminOrderVO;
import com.xiaoyangtuo.o2o.vo.AdminProfileVO;
import com.xiaoyangtuo.o2o.vo.AdminReviewVO;
import com.xiaoyangtuo.o2o.vo.AdminServiceVO;
import com.xiaoyangtuo.o2o.vo.AdminUserVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class AdminDataSupport {

    private final AdminUserMapper adminUserMapper;
    private final UserMapper userMapper;
    private final UserAddressMapper userAddressMapper;
    private final MerchantApplyMapper merchantApplyMapper;
    private final MerchantMapper merchantMapper;
    private final ShopMapper shopMapper;
    private final ServiceCategoryMapper serviceCategoryMapper;
    private final ServiceItemMapper serviceItemMapper;
    private final ServiceOptionConfigMapper serviceOptionConfigMapper;
    private final OrdersMapper ordersMapper;
    private final OrderOptionMapper orderOptionMapper;
    private final PaymentRecordMapper paymentRecordMapper;
    private final ReviewMapper reviewMapper;
    private final CouponMapper couponMapper;
    private final FinanceRecordMapper financeRecordMapper;
    private final ChatMessageMapper chatMessageMapper;
    private final SystemConfigMapper systemConfigMapper;
    private final NoticeMapper noticeMapper;
    private final BannerMapper bannerMapper;
    private final OperationLogMapper operationLogMapper;
    private final RefundRecordMapper refundRecordMapper;

    public AdminDataSupport(AdminUserMapper adminUserMapper,
                            UserMapper userMapper,
                            UserAddressMapper userAddressMapper,
                            MerchantApplyMapper merchantApplyMapper,
                            MerchantMapper merchantMapper,
                            ShopMapper shopMapper,
                            ServiceCategoryMapper serviceCategoryMapper,
                            ServiceItemMapper serviceItemMapper,
                            ServiceOptionConfigMapper serviceOptionConfigMapper,
                            OrdersMapper ordersMapper,
                            OrderOptionMapper orderOptionMapper,
                            PaymentRecordMapper paymentRecordMapper,
                            ReviewMapper reviewMapper,
                            CouponMapper couponMapper,
                            FinanceRecordMapper financeRecordMapper,
                            ChatMessageMapper chatMessageMapper,
                            SystemConfigMapper systemConfigMapper,
                            NoticeMapper noticeMapper,
                            BannerMapper bannerMapper,
                            OperationLogMapper operationLogMapper,
                            RefundRecordMapper refundRecordMapper) {
        this.adminUserMapper = adminUserMapper;
        this.userMapper = userMapper;
        this.userAddressMapper = userAddressMapper;
        this.merchantApplyMapper = merchantApplyMapper;
        this.merchantMapper = merchantMapper;
        this.shopMapper = shopMapper;
        this.serviceCategoryMapper = serviceCategoryMapper;
        this.serviceItemMapper = serviceItemMapper;
        this.serviceOptionConfigMapper = serviceOptionConfigMapper;
        this.ordersMapper = ordersMapper;
        this.orderOptionMapper = orderOptionMapper;
        this.paymentRecordMapper = paymentRecordMapper;
        this.reviewMapper = reviewMapper;
        this.couponMapper = couponMapper;
        this.financeRecordMapper = financeRecordMapper;
        this.chatMessageMapper = chatMessageMapper;
        this.systemConfigMapper = systemConfigMapper;
        this.noticeMapper = noticeMapper;
        this.bannerMapper = bannerMapper;
        this.operationLogMapper = operationLogMapper;
        this.refundRecordMapper = refundRecordMapper;
    }

    public Long currentAdminId() {
        Long adminId = LoginUserContext.getUserId();
        if (adminId == null) {
            throw new BusinessException(401, "Please login first");
        }
        return adminId;
    }

    public AdminUser currentAdmin() {
        return requireAdmin(currentAdminId());
    }

    public AdminUser requireAdmin(Long id) {
        AdminUser entity = adminUserMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Admin account not found");
        }
        return entity;
    }

    public User requireUser(Long id) {
        User entity = userMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("User not found");
        }
        return entity;
    }

    public MerchantApply requireMerchantApply(Long id) {
        MerchantApply entity = merchantApplyMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Merchant application not found");
        }
        return entity;
    }

    public Merchant requireMerchant(Long id) {
        Merchant entity = merchantMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Merchant not found");
        }
        return entity;
    }

    public Shop requireShop(Long id) {
        Shop entity = shopMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Shop not found");
        }
        return entity;
    }

    public ServiceCategory requireCategory(Long id) {
        ServiceCategory entity = serviceCategoryMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Category not found");
        }
        return entity;
    }

    public ServiceItem requireService(Long id) {
        ServiceItem entity = serviceItemMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Service not found");
        }
        return entity;
    }

    public Orders requireOrder(Long id) {
        Orders entity = ordersMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Order not found");
        }
        return entity;
    }

    public Review requireReview(Long id) {
        Review entity = reviewMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Review not found");
        }
        return entity;
    }

    public Coupon requireCoupon(Long id) {
        Coupon entity = couponMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Coupon not found");
        }
        return entity;
    }

    public Notice requireNotice(Long id) {
        Notice entity = noticeMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Notice not found");
        }
        return entity;
    }

    public Banner requireBanner(Long id) {
        Banner entity = bannerMapper.selectById(id);
        if (entity == null) {
            throw new BusinessException("Banner not found");
        }
        return entity;
    }

    public RefundRecord latestRefundByOrderId(Long orderId) {
        return refundRecordMapper.selectList(new LambdaQueryWrapper<RefundRecord>()
                        .eq(RefundRecord::getOrderId, orderId)
                        .orderByDesc(RefundRecord::getCreateTime))
                .stream()
                .findFirst()
                .orElse(null);
    }

    public <T> PageResult<T> paginate(List<T> list, long page, long size) {
        long safePage = Math.max(1L, page);
        long safeSize = Math.max(1L, size);
        if (list == null || list.isEmpty()) {
            return PageResult.empty(safePage, safeSize);
        }
        int from = (int) Math.min((safePage - 1) * safeSize, list.size());
        int to = (int) Math.min(from + safeSize, list.size());
        if (from >= to) {
            return PageResult.empty(safePage, safeSize);
        }
        return PageResult.of(list.subList(from, to), list.size(), safePage, safeSize);
    }

    public boolean inDateRange(LocalDateTime value, LocalDate startDate, LocalDate endDate) {
        if (value == null) {
            return false;
        }
        LocalDate date = value.toLocalDate();
        if (startDate != null && date.isBefore(startDate)) {
            return false;
        }
        return endDate == null || !date.isAfter(endDate);
    }

    public String toFrontendEnableStatus(String dbStatus) {
        return Constants.USER_STATUS_NORMAL.equals(dbStatus)
                || Constants.MERCHANT_STATUS_NORMAL.equals(dbStatus)
                || Constants.ADMIN_STATUS_NORMAL.equals(dbStatus) ? "enabled" : "disabled";
    }

    public String enableStatusText(String frontendStatus) {
        return "enabled".equals(frontendStatus) ? "启用中" : "已禁用";
    }

    public String auditStatusText(String value) {
        return switch (StringUtils.defaultString(value)) {
            case Constants.AUDIT_APPROVED -> "已通过";
            case Constants.AUDIT_REJECTED -> "已驳回";
            default -> "待审核";
        };
    }

    public String categoryStatusText(String value) {
        return "enabled".equals(value) ? "启用" : "禁用";
    }

    public String serviceViewStatus(ServiceItem service) {
        if (service == null) {
            return "";
        }
        if (Constants.SERVICE_REVIEW_DRAFT.equals(service.getReviewStatus())) {
            return Constants.SERVICE_REVIEW_DRAFT;
        }
        if (Constants.SERVICE_REVIEW_PENDING.equals(service.getReviewStatus())) {
            return Constants.SERVICE_REVIEW_PENDING;
        }
        if (Constants.SERVICE_REVIEW_REJECTED.equals(service.getReviewStatus())) {
            return Constants.SERVICE_REVIEW_REJECTED;
        }
        if (Constants.SERVICE_SALE_ONLINE.equals(service.getSaleStatus())) {
            return Constants.SERVICE_SALE_ONLINE;
        }
        return Constants.SERVICE_SALE_OFFLINE;
    }

    public String serviceStatusText(String value) {
        return switch (StringUtils.defaultString(value)) {
            case Constants.SERVICE_REVIEW_DRAFT -> "草稿";
            case Constants.SERVICE_REVIEW_PENDING -> "待审核";
            case Constants.SERVICE_REVIEW_REJECTED -> "审核驳回";
            case Constants.SERVICE_SALE_ONLINE -> "已上架";
            case Constants.SERVICE_SALE_OFFLINE -> "已下架";
            default -> value;
        };
    }

    public String orderStatusText(String value) {
        return switch (StringUtils.defaultString(value)) {
            case Constants.ORDER_PENDING_PAYMENT -> "待支付";
            case Constants.ORDER_PENDING_ACCEPT -> "待接单";
            case Constants.ORDER_IN_SERVICE -> "服务中";
            case Constants.ORDER_PENDING_REVIEW -> "待评价";
            case Constants.ORDER_REVIEWED -> "已评价";
            case Constants.ORDER_CANCELED -> "已取消";
            case Constants.ORDER_REFUNDING -> "退款中";
            case Constants.ORDER_REFUNDED -> "已退款";
            default -> value;
        };
    }

    public String payStatusText(String value) {
        return switch (StringUtils.defaultString(value)) {
            case Constants.PAY_UNPAID -> "未支付";
            case Constants.PAY_PAID -> "已支付";
            case Constants.PAY_REFUNDING -> "退款中";
            case Constants.PAY_REFUNDED -> "已退款";
            default -> value;
        };
    }

    public String reviewViewStatus(String value) {
        return Constants.REVIEW_STATUS_NORMAL.equals(value) ? "visible" : "hidden";
    }

    public String reviewStatusText(String value) {
        return "hidden".equals(reviewViewStatus(value)) ? "已隐藏" : "展示中";
    }

    public String couponStatusView(String value) {
        return switch (StringUtils.defaultString(value)) {
            case Constants.COUPON_ENABLED -> "active";
            case Constants.COUPON_EXPIRED -> "ended";
            default -> value;
        };
    }

    public String couponStatusDb(String value) {
        return switch (StringUtils.defaultString(value)) {
            case "active" -> Constants.COUPON_ENABLED;
            case "ended" -> Constants.COUPON_EXPIRED;
            default -> value;
        };
    }

    public String couponStatusText(String value) {
        return switch (couponStatusView(value)) {
            case "active" -> "已上架";
            case "disabled" -> "已下架";
            case "ended" -> "已过期";
            default -> value;
        };
    }

    public String noticePositionText(String value) {
        return switch (StringUtils.defaultString(value)) {
            case Constants.NOTICE_POSITION_USER -> "用户端";
            case Constants.NOTICE_POSITION_MERCHANT -> "商家端";
            default -> "全部";
        };
    }

    public String noticeStatusText(String value) {
        return Constants.NOTICE_STATUS_ENABLED.equals(value) ? "启用" : "停用";
    }

    public String bannerStatusText(String value) {
        return Constants.BANNER_STATUS_ENABLED.equals(value) ? "启用" : "停用";
    }

    public AdminProfileVO toAdminProfileVO(AdminUser entity) {
        AdminProfileVO vo = new AdminProfileVO();
        vo.setId(entity.getId());
        vo.setUsername(entity.getUsername());
        vo.setNickname(entity.getNickname());
        vo.setAvatar(entity.getAvatar());
        vo.setPhone(entity.getPhone());
        vo.setStatus(toFrontendEnableStatus(entity.getStatus()));
        vo.setRole(Constants.ROLE_ADMIN);
        vo.setLastLoginTime(entity.getLastLoginTime());
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }

    public AdminAccountVO toAdminAccountVO(AdminUser entity) {
        AdminAccountVO vo = new AdminAccountVO();
        vo.setId(entity.getId());
        vo.setUsername(entity.getUsername());
        vo.setName(entity.getNickname());
        vo.setNickname(entity.getNickname());
        vo.setRole(Constants.ROLE_ADMIN);
        vo.setAvatar(entity.getAvatar());
        vo.setPhone(entity.getPhone());
        vo.setStatus(toFrontendEnableStatus(entity.getStatus()));
        vo.setStatusText(enableStatusText(vo.getStatus()));
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }

    public AdminUserVO toAdminUserListVO(User user) {
        AdminUserVO vo = new AdminUserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setNickname(user.getUsername());
        vo.setPhone(user.getPhone());
        vo.setAvatar(user.getAvatar());
        vo.setGender(user.getGender());
        vo.setCity(firstAddressArea(user.getId()));
        vo.setRemark(buildUserRemark(user.getId()));
        vo.setStatus(toFrontendEnableStatus(user.getStatus()));
        vo.setStatusText(enableStatusText(vo.getStatus()));
        vo.setLastLoginTime(user.getLastLoginTime());
        vo.setRegisterTime(user.getCreateTime());
        vo.setCreateTime(user.getCreateTime());
        vo.setOrderCount(ordersMapper.selectCount(new LambdaQueryWrapper<Orders>().eq(Orders::getUserId, user.getId())));
        return vo;
    }

    public AdminUserVO toAdminUserDetailVO(User user) {
        AdminUserVO vo = toAdminUserListVO(user);
        vo.setAddressCount(userAddressMapper.selectCount(new LambdaQueryWrapper<UserAddress>().eq(UserAddress::getUserId, user.getId())));
        vo.setReviewCount(reviewMapper.selectCount(new LambdaQueryWrapper<Review>().eq(Review::getUserId, user.getId())));
        vo.setOrders(ordersMapper.selectList(new LambdaQueryWrapper<Orders>()
                        .eq(Orders::getUserId, user.getId())
                        .orderByDesc(Orders::getCreateTime))
                .stream()
                .limit(8)
                .map(order -> {
                    Merchant merchant = merchantMapper.selectById(order.getMerchantId());
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("orderNo", order.getOrderNo());
                    map.put("serviceName", order.getServiceName());
                    map.put("merchantName", merchant == null ? "" : merchant.getMerchantName());
                    map.put("orderStatus", order.getOrderStatus());
                    map.put("orderStatusText", orderStatusText(order.getOrderStatus()));
                    return map;
                })
                .toList());
        return vo;
    }

    public AdminMerchantApplyVO toMerchantApplyVO(MerchantApply entity) {
        AdminMerchantApplyVO vo = new AdminMerchantApplyVO();
        vo.setId(entity.getId());
        vo.setAccount(entity.getAccount());
        vo.setShopName(entity.getShopName());
        vo.setContactName(entity.getContactName());
        vo.setPhone(entity.getPhone());
        vo.setMainServices(entity.getMainServices());
        vo.setMainServiceType(firstCsv(entity.getMainServices()));
        vo.setAddress(entity.getShopAddress());
        vo.setShopAddress(entity.getShopAddress());
        vo.setServiceArea(entity.getServiceArea());
        vo.setBusinessHours(entity.getBusinessHours());
        vo.setDescription(entity.getDescription());
        vo.setLicenseImage(entity.getLicenseImage());
        vo.setIdCardImage(entity.getIdCardImage());
        vo.setCoverImage(entity.getCoverImage());
        vo.setLicenses(Stream.of(entity.getLicenseImage(), entity.getIdCardImage(), entity.getCoverImage())
                .filter(StringUtils::isNotBlank)
                .toList());
        vo.setStatus(entity.getApplyStatus());
        vo.setStatusText(auditStatusText(entity.getApplyStatus()));
        vo.setRejectReason(entity.getRejectReason());
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }

    public AdminMerchantVO toMerchantVO(Merchant entity) {
        Shop shop = shopMapper.selectOne(new LambdaQueryWrapper<Shop>().eq(Shop::getMerchantId, entity.getId()).last("limit 1"));
        AdminMerchantVO vo = new AdminMerchantVO();
        vo.setId(entity.getId());
        vo.setAccount(entity.getAccount());
        vo.setName(entity.getMerchantName());
        vo.setMerchantName(entity.getMerchantName());
        vo.setContactName(entity.getContactName());
        vo.setPhone(entity.getPhone());
        vo.setAvatar(entity.getAvatar());
        vo.setStatus(toFrontendEnableStatus(entity.getStatus()));
        vo.setStatusText(enableStatusText(vo.getStatus()));
        vo.setAuditStatus(entity.getAuditStatus());
        vo.setAuditStatusText(auditStatusText(entity.getAuditStatus()));
        vo.setShopName(shop == null ? "" : shop.getShopName());
        vo.setShopStatus(shop == null ? "" : shop.getStatus());
        vo.setBusinessStatus(shop == null ? "" : shop.getStatus());
        vo.setAddress(shop == null ? "" : shop.getAddress());
        vo.setMainServices(shop == null ? Collections.emptyList() : splitCsv(shop.getMainServices()));
        vo.setScore(shop == null || shop.getScore() == null ? BigDecimal.ZERO : shop.getScore());
        vo.setServiceCount(serviceItemMapper.selectCount(new LambdaQueryWrapper<ServiceItem>().eq(ServiceItem::getMerchantId, entity.getId())));
        vo.setOrderCount(ordersMapper.selectCount(new LambdaQueryWrapper<Orders>().eq(Orders::getMerchantId, entity.getId())));
        vo.setReviewCount(reviewMapper.selectCount(new LambdaQueryWrapper<Review>().eq(Review::getMerchantId, entity.getId())));
        vo.setRevenue(sumPayAmount(ordersMapper.selectList(new LambdaQueryWrapper<Orders>().eq(Orders::getMerchantId, entity.getId()))));
        vo.setRegisterTime(entity.getCreateTime());
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }

    public AdminCategoryVO toCategoryVO(ServiceCategory entity) {
        AdminCategoryVO vo = new AdminCategoryVO();
        vo.setId(entity.getId());
        vo.setName(entity.getName());
        vo.setCode(entity.getCode());
        vo.setCategoryType(entity.getCode());
        vo.setIcon(entity.getIcon());
        vo.setImage(entity.getImage());
        vo.setDescription(entity.getDescription());
        vo.setSort(entity.getSort());
        vo.setStatus(entity.getStatus());
        vo.setStatusText(categoryStatusText(entity.getStatus()));
        return vo;
    }

    public AdminServiceVO toServiceVO(ServiceItem entity) {
        Merchant merchant = merchantMapper.selectById(entity.getMerchantId());
        Shop shop = shopMapper.selectById(entity.getShopId());
        AdminServiceVO vo = new AdminServiceVO();
        vo.setId(entity.getId());
        vo.setMerchantId(entity.getMerchantId());
        vo.setShopId(entity.getShopId());
        vo.setCategoryId(entity.getCategoryId());
        vo.setName(entity.getName());
        vo.setMerchantName(merchant == null ? "" : merchant.getMerchantName());
        vo.setShopName(shop == null ? "" : shop.getShopName());
        vo.setCategoryName(entity.getCategoryName());
        vo.setCategoryType(entity.getCategoryType());
        vo.setCoverImage(entity.getCoverImage());
        vo.setPrice(entity.getPrice());
        vo.setOriginalPrice(entity.getOriginalPrice());
        vo.setDuration(entity.getDuration());
        vo.setServiceArea(entity.getServiceArea());
        vo.setDescription(entity.getDescription());
        vo.setDetail(entity.getDetail());
        vo.setTags(entity.getTags());
        vo.setScore(entity.getScore());
        vo.setSales(entity.getSales());
        vo.setReviewStatus(entity.getReviewStatus());
        vo.setSaleStatus(entity.getSaleStatus());
        vo.setRejectReason(entity.getRejectReason());
        vo.setStatus(serviceViewStatus(entity));
        vo.setStatusText(serviceStatusText(vo.getStatus()));
        vo.setUpdateTime(entity.getUpdateTime());
        vo.setOptionConfigs(serviceOptionConfigMapper.selectList(new LambdaQueryWrapper<ServiceOptionConfig>()
                        .eq(ServiceOptionConfig::getServiceId, entity.getId())
                        .orderByAsc(ServiceOptionConfig::getSort))
                .stream()
                .map(this::toOptionConfigMap)
                .toList());
        return vo;
    }

    public AdminOrderVO toOrderVO(Orders order) {
        Merchant merchant = merchantMapper.selectById(order.getMerchantId());
        Shop shop = shopMapper.selectById(order.getShopId());
        AdminOrderVO vo = new AdminOrderVO();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setUserId(order.getUserId());
        vo.setUserName(order.getUserName());
        vo.setUserPhone(order.getUserPhone());
        vo.setMerchantId(order.getMerchantId());
        vo.setMerchantName(merchant == null ? "" : merchant.getMerchantName());
        vo.setShopName(shop == null ? "" : shop.getShopName());
        vo.setServiceName(order.getServiceName());
        vo.setServiceCategory(order.getServiceCategory());
        vo.setCategoryType(findServiceCategoryType(order.getServiceId()));
        vo.setPayAmount(order.getPayAmount());
        vo.setPayType(order.getPayType());
        vo.setPayStatus(order.getPayStatus());
        vo.setPayStatusText(payStatusText(order.getPayStatus()));
        vo.setOrderStatus(order.getOrderStatus());
        vo.setOrderStatusText(orderStatusText(order.getOrderStatus()));
        vo.setAppointmentTime(order.getAppointmentTime());
        vo.setCreateTime(order.getCreateTime());
        return vo;
    }

    public AdminOrderDetailVO toOrderDetailVO(Orders order) {
        User user = userMapper.selectById(order.getUserId());
        Merchant merchant = merchantMapper.selectById(order.getMerchantId());
        Shop shop = shopMapper.selectById(order.getShopId());
        ServiceItem service = serviceItemMapper.selectById(order.getServiceId());
        PaymentRecord paymentRecord = paymentRecordMapper.selectList(new LambdaQueryWrapper<PaymentRecord>()
                        .eq(PaymentRecord::getOrderId, order.getId())
                        .orderByDesc(PaymentRecord::getCreateTime))
                .stream()
                .findFirst()
                .orElse(null);
        Review review = reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                        .eq(Review::getOrderId, order.getId())
                        .orderByDesc(Review::getCreateTime))
                .stream()
                .findFirst()
                .orElse(null);
        RefundRecord refundRecord = latestRefundByOrderId(order.getId());

        AdminOrderDetailVO vo = new AdminOrderDetailVO();

        Map<String, Object> orderInfo = new LinkedHashMap<>();
        orderInfo.put("id", order.getId());
        orderInfo.put("orderNo", order.getOrderNo());
        orderInfo.put("serviceName", order.getServiceName());
        orderInfo.put("serviceImage", order.getServiceImage());
        orderInfo.put("serviceCategory", order.getServiceCategory());
        orderInfo.put("serviceAddress", order.getServiceAddress());
        orderInfo.put("appointmentTime", order.getAppointmentTime());
        orderInfo.put("remark", order.getRemark());
        orderInfo.put("amount", order.getAmount());
        orderInfo.put("couponAmount", order.getCouponAmount());
        orderInfo.put("platformDiscount", order.getPlatformDiscount());
        orderInfo.put("payAmount", order.getPayAmount());
        orderInfo.put("payType", order.getPayType());
        orderInfo.put("payStatus", order.getPayStatus());
        orderInfo.put("payStatusText", payStatusText(order.getPayStatus()));
        orderInfo.put("orderStatus", order.getOrderStatus());
        orderInfo.put("orderStatusText", orderStatusText(order.getOrderStatus()));
        orderInfo.put("createTime", order.getCreateTime());
        orderInfo.put("payTime", order.getPayTime());
        orderInfo.put("acceptTime", order.getAcceptTime());
        orderInfo.put("finishTime", order.getFinishTime());
        orderInfo.put("cancelTime", order.getCancelTime());
        orderInfo.put("abnormal", Objects.equals(order.getAbnormal(), 1));
        orderInfo.put("abnormalRemark", order.getAbnormalRemark());
        vo.setOrderInfo(orderInfo);

        Map<String, Object> userInfo = new LinkedHashMap<>();
        if (user != null) {
            userInfo.put("id", user.getId());
            userInfo.put("username", user.getUsername());
            userInfo.put("phone", user.getPhone());
            userInfo.put("status", toFrontendEnableStatus(user.getStatus()));
        }
        vo.setUserInfo(userInfo);

        Map<String, Object> merchantInfo = new LinkedHashMap<>();
        if (merchant != null) {
            merchantInfo.put("id", merchant.getId());
            merchantInfo.put("merchantName", merchant.getMerchantName());
            merchantInfo.put("contactName", merchant.getContactName());
            merchantInfo.put("phone", merchant.getPhone());
            merchantInfo.put("status", merchant.getStatus());
        }
        vo.setMerchantInfo(merchantInfo);

        Map<String, Object> shopInfo = new LinkedHashMap<>();
        if (shop != null) {
            shopInfo.put("id", shop.getId());
            shopInfo.put("shopName", shop.getShopName());
            shopInfo.put("phone", shop.getPhone());
            shopInfo.put("address", shop.getAddress());
            shopInfo.put("status", shop.getStatus());
        }
        vo.setShopInfo(shopInfo);

        Map<String, Object> serviceInfo = new LinkedHashMap<>();
        if (service != null) {
            serviceInfo.put("id", service.getId());
            serviceInfo.put("name", service.getName());
            serviceInfo.put("categoryName", service.getCategoryName());
            serviceInfo.put("categoryType", service.getCategoryType());
            serviceInfo.put("price", service.getPrice());
            serviceInfo.put("coverImage", service.getCoverImage());
        }
        vo.setServiceInfo(serviceInfo);

        vo.setServiceOptions(orderOptionMapper.selectList(new LambdaQueryWrapper<OrderOption>()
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
                .toList());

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

        Map<String, Object> refundInfo = new LinkedHashMap<>();
        if (refundRecord != null) {
            refundInfo.put("refundAmount", refundRecord.getRefundAmount());
            refundInfo.put("refundReason", refundRecord.getRefundReason());
            refundInfo.put("refundStatus", refundRecord.getRefundStatus());
            refundInfo.put("handleRemark", refundRecord.getHandleRemark());
            refundInfo.put("createTime", refundRecord.getCreateTime());
        }
        vo.setRefundInfo(refundInfo);

        vo.setReview(review == null ? null : toReviewVO(review));
        vo.setTimeline(buildOrderTimeline(order, review));
        return vo;
    }

    public AdminReviewVO toReviewVO(Review entity) {
        AdminReviewVO vo = new AdminReviewVO();
        vo.setId(entity.getId());
        vo.setOrderId(entity.getOrderId());
        vo.setOrderNo(entity.getOrderNo());
        vo.setMerchantId(entity.getMerchantId());
        vo.setServiceId(entity.getServiceId());
        vo.setUserName(Integer.valueOf(1).equals(entity.getAnonymous()) ? "匿名用户" : entity.getUserName());
        Merchant merchant = merchantMapper.selectById(entity.getMerchantId());
        vo.setMerchantName(merchant == null ? "" : merchant.getMerchantName());
        vo.setServiceName(entity.getServiceName());
        vo.setScore(entity.getScore());
        vo.setAttitudeScore(entity.getAttitudeScore());
        vo.setQualityScore(entity.getQualityScore());
        vo.setPunctualScore(entity.getPunctualScore());
        vo.setContent(entity.getContent());
        vo.setAnonymous(Integer.valueOf(1).equals(entity.getAnonymous()));
        vo.setReply(entity.getReply());
        vo.setReplyTime(entity.getReplyTime());
        vo.setStatus(reviewViewStatus(entity.getStatus()));
        vo.setStatusText(reviewStatusText(entity.getStatus()));
        vo.setComplaint(entity.getScore() != null && entity.getScore() <= 2 ? "低分评价" : "");
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }

    public AdminCouponVO toCouponVO(Coupon entity) {
        AdminCouponVO vo = new AdminCouponVO();
        vo.setId(entity.getId());
        vo.setName(entity.getName());
        vo.setCreatorType(entity.getCreatorType());
        vo.setAmount(entity.getAmount());
        vo.setCondition(entity.getConditionAmount());
        vo.setConditionAmount(entity.getConditionAmount());
        vo.setApplyCategory(entity.getApplyCategory());
        vo.setApplyServiceIds(entity.getApplyServiceIds());
        vo.setStartTime(entity.getStartTime());
        vo.setEndTime(entity.getEndTime());
        vo.setTotalCount(entity.getTotalCount());
        vo.setReceivedCount(entity.getReceivedCount());
        vo.setUsedCount(entity.getUsedCount());
        vo.setStatus(couponStatusView(entity.getStatus()));
        vo.setStatusText(couponStatusText(entity.getStatus()));
        vo.setInstruction(entity.getInstruction());
        return vo;
    }

    public AdminNoticeVO toNoticeVO(Notice entity) {
        AdminNoticeVO vo = new AdminNoticeVO();
        vo.setId(entity.getId());
        vo.setTitle(entity.getTitle());
        vo.setContent(entity.getContent());
        vo.setPosition(entity.getPosition());
        vo.setPositionText(noticePositionText(entity.getPosition()));
        vo.setStatus(entity.getStatus());
        vo.setStatusText(noticeStatusText(entity.getStatus()));
        vo.setPublishTime(entity.getPublishTime());
        return vo;
    }

    public AdminBannerVO toBannerVO(Banner entity) {
        AdminBannerVO vo = new AdminBannerVO();
        vo.setId(entity.getId());
        vo.setTitle(entity.getTitle());
        vo.setImage(entity.getImage());
        vo.setLinkUrl(entity.getLinkUrl());
        vo.setSort(entity.getSort());
        vo.setStatus(entity.getStatus());
        vo.setStatusText(bannerStatusText(entity.getStatus()));
        return vo;
    }

    public AdminLogVO toLogVO(OperationLog entity) {
        AdminLogVO vo = new AdminLogVO();
        vo.setId(entity.getId());
        vo.setOperator(entity.getOperatorName());
        vo.setOperatorName(entity.getOperatorName());
        vo.setModule(entity.getModule());
        vo.setOperation(entity.getOperation());
        vo.setContent(entity.getContent());
        vo.setIp(entity.getIp());
        vo.setStatus(entity.getResult());
        vo.setResult(entity.getResult());
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }

    public AdminFinanceRecordVO toFinanceRecordVO(FinanceRecord entity) {
        AdminFinanceRecordVO vo = new AdminFinanceRecordVO();
        vo.setId(entity.getId());
        vo.setOrderNo(entity.getOrderNo());
        User user = userMapper.selectById(entity.getUserId());
        Merchant merchant = merchantMapper.selectById(entity.getMerchantId());
        vo.setUserName(user == null ? "" : user.getUsername());
        vo.setMerchantName(merchant == null ? "" : merchant.getMerchantName());
        vo.setServiceName(entity.getServiceName());
        vo.setAmount(entity.getPayAmount());
        vo.setCouponAmount(entity.getCouponAmount());
        vo.setPayAmount(entity.getActualAmount() == null ? entity.getPayAmount() : entity.getActualAmount());
        vo.setPayType(entity.getPayType());
        vo.setPayTime(entity.getCreateTime());
        vo.setRefundStatus(Constants.FINANCE_TYPE_REFUND.equals(entity.getFinanceType()) ? "已退款" : "正常");
        vo.setPlatformFee(entity.getPlatformFee());
        vo.setMerchantSettlement(entity.getMerchantAmount());
        return vo;
    }

    public List<Map<String, Object>> buildOrderTimeline(Orders order, Review review) {
        List<Map<String, Object>> timeline = new ArrayList<>();
        timeline.add(timelineItem("订单已提交", order.getCreateTime(), "用户提交了预约服务订单"));
        if (order.getPayTime() != null) {
            timeline.add(timelineItem("支付成功", order.getPayTime(), "订单已完成支付"));
        }
        if (order.getAcceptTime() != null) {
            timeline.add(timelineItem("商家已接单", order.getAcceptTime(), "商家已确认安排服务"));
        }
        if (order.getFinishTime() != null) {
            timeline.add(timelineItem("服务已完成", order.getFinishTime(), "商家已标记服务完成"));
        }
        if (review != null) {
            timeline.add(timelineItem("用户已评价", review.getCreateTime(), "用户已提交服务评价"));
        }
        if (order.getCancelTime() != null) {
            timeline.add(timelineItem("订单已取消", order.getCancelTime(), "订单已被取消"));
        }
        return timeline;
    }

    public Map<String, Object> toOptionConfigMap(ServiceOptionConfig entity) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", entity.getId());
        map.put("serviceId", entity.getServiceId());
        map.put("categoryType", entity.getCategoryType());
        map.put("optionKey", entity.getOptionKey());
        map.put("optionLabel", entity.getOptionLabel());
        map.put("optionType", entity.getOptionType());
        map.put("optionValues", splitCsv(entity.getOptionValues()));
        map.put("required", Objects.equals(entity.getRequired(), 1));
        map.put("sort", entity.getSort());
        return map;
    }

    public Map<String, Object> buildAdminOptions() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("merchants", merchantMapper.selectList(new LambdaQueryWrapper<Merchant>()
                        .orderByDesc(Merchant::getCreateTime))
                .stream()
                .map(item -> option(item.getId(), item.getMerchantName()))
                .toList());
        map.put("users", userMapper.selectList(new LambdaQueryWrapper<User>()
                        .orderByDesc(User::getCreateTime))
                .stream()
                .map(item -> option(item.getId(), item.getUsername()))
                .toList());
        map.put("categories", serviceCategoryMapper.selectList(new LambdaQueryWrapper<ServiceCategory>()
                        .eq(ServiceCategory::getStatus, "enabled")
                        .orderByAsc(ServiceCategory::getSort))
                .stream()
                .map(item -> option(item.getCode(), item.getName()))
                .toList());
        return map;
    }

    public void recordLog(String module, String operation, String content, String result) {
        OperationLog log = new OperationLog();
        AdminUser admin = currentAdmin();
        log.setOperatorId(admin.getId());
        log.setOperatorRole(Constants.ROLE_ADMIN);
        log.setOperatorName(admin.getNickname() == null ? admin.getUsername() : admin.getNickname());
        log.setModule(module);
        log.setOperation(operation);
        log.setContent(content);
        log.setIp("127.0.0.1");
        log.setResult(result);
        log.setCreateTime(LocalDateTime.now());
        operationLogMapper.insert(log);
    }

    public BigDecimal sumPayAmount(List<Orders> orders) {
        return orders.stream()
                .map(Orders::getPayAmount)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<String> splitCsv(String text) {
        if (StringUtils.isBlank(text)) {
            return Collections.emptyList();
        }
        return Stream.of(text.split(","))
                .map(String::trim)
                .filter(StringUtils::isNotBlank)
                .toList();
    }

    public String joinCsv(List<String> values) {
        if (values == null || values.isEmpty()) {
            return "";
        }
        return values.stream().filter(StringUtils::isNotBlank).collect(Collectors.joining(","));
    }

    public String firstCsv(String text) {
        return splitCsv(text).stream().findFirst().orElse("");
    }

    public String firstAddressArea(Long userId) {
        return userAddressMapper.selectList(new LambdaQueryWrapper<UserAddress>()
                        .eq(UserAddress::getUserId, userId)
                        .orderByDesc(UserAddress::getIsDefault)
                        .orderByDesc(UserAddress::getCreateTime))
                .stream()
                .map(UserAddress::getArea)
                .filter(StringUtils::isNotBlank)
                .findFirst()
                .orElse("");
    }

    public String buildUserRemark(Long userId) {
        long orderCount = ordersMapper.selectCount(new LambdaQueryWrapper<Orders>().eq(Orders::getUserId, userId));
        if (orderCount >= 5) {
            return "高频复购用户";
        }
        long lowScoreCount = reviewMapper.selectList(new LambdaQueryWrapper<Review>().eq(Review::getUserId, userId)).stream()
                .filter(item -> item.getScore() != null && item.getScore() <= 2)
                .count();
        if (lowScoreCount > 0) {
            return "存在低分评价记录";
        }
        return "普通用户";
    }

    public String findServiceCategoryType(Long serviceId) {
        ServiceItem item = serviceItemMapper.selectById(serviceId);
        return item == null ? "" : item.getCategoryType();
    }

    public List<Orders> allOrders() {
        return ordersMapper.selectList(new LambdaQueryWrapper<Orders>());
    }

    public List<User> allUsers() {
        return userMapper.selectList(new LambdaQueryWrapper<User>());
    }

    public List<Merchant> allMerchants() {
        return merchantMapper.selectList(new LambdaQueryWrapper<Merchant>());
    }

    public List<Shop> allShops() {
        return shopMapper.selectList(new LambdaQueryWrapper<Shop>());
    }

    public List<ServiceItem> allServices() {
        return serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>());
    }

    public List<Review> allReviews() {
        return reviewMapper.selectList(new LambdaQueryWrapper<Review>());
    }

    public List<FinanceRecord> allFinanceRecords() {
        return financeRecordMapper.selectList(new LambdaQueryWrapper<FinanceRecord>());
    }

    public List<Coupon> allCoupons() {
        return couponMapper.selectList(new LambdaQueryWrapper<Coupon>());
    }

    public List<Notice> allNotices() {
        return noticeMapper.selectList(new LambdaQueryWrapper<Notice>());
    }

    public List<Banner> allBanners() {
        return bannerMapper.selectList(new LambdaQueryWrapper<Banner>());
    }

    public List<SystemConfig> allConfigs() {
        return systemConfigMapper.selectList(new LambdaQueryWrapper<SystemConfig>());
    }

    public List<RefundRecord> allRefunds() {
        return refundRecordMapper.selectList(new LambdaQueryWrapper<RefundRecord>());
    }

    public List<ChatMessage> allMessages() {
        return chatMessageMapper.selectList(new LambdaQueryWrapper<ChatMessage>());
    }

    public List<AdminLogVO> sortLogs(List<OperationLog> logs) {
        return logs.stream()
                .sorted(Comparator.comparing(OperationLog::getCreateTime, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .map(this::toLogVO)
                .toList();
    }

    private Map<String, Object> timelineItem(String label, LocalDateTime time, String desc) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("label", label);
        map.put("time", time);
        map.put("desc", desc);
        return map;
    }

    private Map<String, Object> option(Object value, String label) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("value", value);
        map.put("label", label);
        return map;
    }
}
