package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.ServiceOptionConfigDTO;
import com.xiaoyangtuo.o2o.entity.ChatMessage;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.OrderOption;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.PaymentRecord;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.entity.ServiceCategory;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.ServiceOptionConfig;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.ChatMessageMapper;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.OrderOptionMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.PaymentRecordMapper;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceCategoryMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceOptionConfigMapper;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.security.LoginUserContext;
import com.xiaoyangtuo.o2o.vo.MerchantChatMessageVO;
import com.xiaoyangtuo.o2o.vo.MerchantCouponVO;
import com.xiaoyangtuo.o2o.vo.MerchantOrderDetailVO;
import com.xiaoyangtuo.o2o.vo.MerchantOrderListVO;
import com.xiaoyangtuo.o2o.vo.MerchantProfileVO;
import com.xiaoyangtuo.o2o.vo.MerchantReviewVO;
import com.xiaoyangtuo.o2o.vo.MerchantServiceDetailVO;
import com.xiaoyangtuo.o2o.vo.MerchantServiceListVO;
import com.xiaoyangtuo.o2o.vo.MerchantShopVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class MerchantDataSupport {

    private static final Map<String, List<OptionTemplate>> OPTION_TEMPLATES = buildOptionTemplates();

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
    private final ChatMessageMapper chatMessageMapper;

    public MerchantDataSupport(MerchantMapper merchantMapper,
                               ShopMapper shopMapper,
                               ServiceCategoryMapper serviceCategoryMapper,
                               ServiceItemMapper serviceItemMapper,
                               ServiceOptionConfigMapper serviceOptionConfigMapper,
                               OrdersMapper ordersMapper,
                               OrderOptionMapper orderOptionMapper,
                               PaymentRecordMapper paymentRecordMapper,
                               ReviewMapper reviewMapper,
                               CouponMapper couponMapper,
                               ChatMessageMapper chatMessageMapper) {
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
        this.chatMessageMapper = chatMessageMapper;
    }

    public Long currentMerchantId() {
        Long merchantId = LoginUserContext.getUserId();
        if (merchantId == null) {
            throw new BusinessException(401, "请先登录");
        }
        return merchantId;
    }

    public Merchant requireCurrentMerchant() {
        return requireMerchant(currentMerchantId());
    }

    public Merchant requireMerchant(Long merchantId) {
        Merchant merchant = merchantMapper.selectById(merchantId);
        if (merchant == null || Integer.valueOf(1).equals(merchant.getDeleted())) {
            throw new BusinessException("商家不存在");
        }
        return merchant;
    }

    public void ensureMerchantCanLogin(Merchant merchant) {
        if (!Constants.MERCHANT_AUDIT_APPROVED.equals(merchant.getAuditStatus())) {
            throw new BusinessException("商家尚未审核通过");
        }
        if (!Constants.MERCHANT_STATUS_NORMAL.equals(merchant.getStatus())) {
            throw new BusinessException("商家账号已被禁用");
        }
    }

    public void ensureMerchantCanOperate(Merchant merchant) {
        ensureMerchantCanLogin(merchant);
    }

    public Shop getCurrentShop() {
        return getShopByMerchantId(currentMerchantId());
    }

    public Shop getShopByMerchantId(Long merchantId) {
        return shopMapper.selectOne(new LambdaQueryWrapper<Shop>()
                .eq(Shop::getMerchantId, merchantId)
                .last("limit 1"));
    }

    public Shop requireCurrentShop() {
        Shop shop = getCurrentShop();
        if (shop == null) {
            throw new BusinessException("当前商家暂未开通店铺");
        }
        return shop;
    }

    public Shop requireShopOwned(Long merchantId, Long shopId) {
        Shop shop = shopMapper.selectById(shopId);
        if (shop == null || Integer.valueOf(1).equals(shop.getDeleted())) {
            throw new BusinessException("店铺不存在");
        }
        if (!Objects.equals(shop.getMerchantId(), merchantId)) {
            throw new BusinessException(403, "无权操作该店铺");
        }
        return shop;
    }

    public ServiceCategory requireEnabledCategory(Long categoryId, String categoryType) {
        ServiceCategory category = null;
        if (categoryId != null) {
            category = serviceCategoryMapper.selectById(categoryId);
        }
        if (category == null && StringUtils.isNotBlank(categoryType)) {
            category = serviceCategoryMapper.selectOne(new LambdaQueryWrapper<ServiceCategory>()
                    .eq(ServiceCategory::getCode, categoryType)
                    .last("limit 1"));
        }
        if (category == null || Integer.valueOf(1).equals(category.getDeleted())) {
            throw new BusinessException("服务分类不存在");
        }
        if (!"enabled".equals(category.getStatus())) {
            throw new BusinessException("服务分类已停用");
        }
        return category;
    }

    public ServiceItem requireServiceOwned(Long merchantId, Long serviceId) {
        ServiceItem serviceItem = serviceItemMapper.selectById(serviceId);
        if (serviceItem == null || Integer.valueOf(1).equals(serviceItem.getDeleted())) {
            throw new BusinessException("服务不存在");
        }
        if (!Objects.equals(serviceItem.getMerchantId(), merchantId)) {
            throw new BusinessException(403, "无权操作该服务");
        }
        return serviceItem;
    }

    public Orders requireOrderOwned(Long merchantId, Long orderId) {
        Orders order = ordersMapper.selectById(orderId);
        if (order == null || Integer.valueOf(1).equals(order.getDeleted())) {
            throw new BusinessException("订单不存在");
        }
        if (!Objects.equals(order.getMerchantId(), merchantId)) {
            throw new BusinessException(403, "无权查看该订单");
        }
        return order;
    }

    public Review requireReviewOwned(Long merchantId, Long reviewId) {
        Review review = reviewMapper.selectById(reviewId);
        if (review == null || Integer.valueOf(1).equals(review.getDeleted())) {
            throw new BusinessException("评价不存在");
        }
        if (!Objects.equals(review.getMerchantId(), merchantId)) {
            throw new BusinessException(403, "无权操作该评价");
        }
        return review;
    }

    public Coupon requireCouponOwned(Long merchantId, Long couponId) {
        Coupon coupon = couponMapper.selectById(couponId);
        if (coupon == null || Integer.valueOf(1).equals(coupon.getDeleted())) {
            throw new BusinessException("优惠券不存在");
        }
        if (!Constants.COUPON_CREATOR_MERCHANT.equals(coupon.getCreatorType())
                || !Objects.equals(coupon.getCreatorId(), merchantId)) {
            throw new BusinessException(403, "无权操作该优惠券");
        }
        return coupon;
    }

    public void ensureShopCanPublish(Shop shop) {
        if (Constants.SHOP_STATUS_DISABLED.equals(shop.getStatus())) {
            throw new BusinessException("店铺已被禁用，无法发布服务");
        }
    }

    public boolean hasActiveOrdersForService(Long merchantId, Long serviceId) {
        return ordersMapper.selectCount(new LambdaQueryWrapper<Orders>()
                .eq(Orders::getMerchantId, merchantId)
                .eq(Orders::getServiceId, serviceId)
                .in(Orders::getOrderStatus, Constants.ORDER_PENDING_ACCEPT, Constants.ORDER_IN_SERVICE)) > 0;
    }

    public MerchantProfileVO toMerchantProfileVO(Merchant merchant) {
        MerchantProfileVO vo = new MerchantProfileVO();
        vo.setId(merchant.getId());
        vo.setAccount(merchant.getAccount());
        vo.setMerchantName(merchant.getMerchantName());
        vo.setName(merchant.getMerchantName());
        vo.setContactName(merchant.getContactName());
        vo.setPhone(merchant.getPhone());
        vo.setAvatar(merchant.getAvatar());
        vo.setStatus(merchant.getStatus());
        vo.setAuditStatus(merchant.getAuditStatus());
        vo.setLastLoginTime(merchant.getLastLoginTime());
        return vo;
    }

    public MerchantShopVO toMerchantShopVO(Shop shop) {
        MerchantShopVO vo = new MerchantShopVO();
        vo.setId(shop.getId());
        vo.setMerchantId(shop.getMerchantId());
        vo.setShopName(shop.getShopName());
        vo.setLogo(shop.getLogo());
        vo.setCover(shop.getCover());
        vo.setDescription(shop.getDescription());
        vo.setPhone(shop.getPhone());
        vo.setAddress(shop.getAddress());
        vo.setLongitude(shop.getLongitude());
        vo.setLatitude(shop.getLatitude());
        vo.setServiceArea(shop.getServiceArea());
        vo.setBusinessHours(shop.getBusinessHours());
        vo.setMainServices(splitCsv(shop.getMainServices()));
        vo.setScore(shop.getScore());
        vo.setStatus(toFrontendShopStatus(shop.getStatus()));
        return vo;
    }

    public MerchantServiceListVO toMerchantServiceListVO(ServiceItem serviceItem) {
        MerchantServiceListVO vo = new MerchantServiceListVO();
        vo.setId(serviceItem.getId());
        vo.setName(serviceItem.getName());
        vo.setCategoryName(serviceItem.getCategoryName());
        vo.setCategoryType(serviceItem.getCategoryType());
        vo.setCoverImage(serviceItem.getCoverImage());
        vo.setPrice(serviceItem.getPrice());
        vo.setOriginalPrice(serviceItem.getOriginalPrice());
        vo.setDuration(serviceItem.getDuration());
        vo.setSales(serviceItem.getSales());
        vo.setScore(serviceItem.getScore());
        vo.setReviewStatus(serviceItem.getReviewStatus());
        vo.setSaleStatus(serviceItem.getSaleStatus());
        vo.setRejectReason(serviceItem.getRejectReason());
        vo.setStatus(resolveServiceDisplayStatus(serviceItem));
        vo.setTags(splitCsv(serviceItem.getTags()));
        vo.setUpdateTime(serviceItem.getUpdateTime());
        return vo;
    }

    public MerchantServiceDetailVO toMerchantServiceDetailVO(ServiceItem serviceItem) {
        MerchantServiceDetailVO vo = new MerchantServiceDetailVO();
        vo.setId(serviceItem.getId());
        vo.setCategoryId(serviceItem.getCategoryId());
        vo.setCategoryName(serviceItem.getCategoryName());
        vo.setCategoryType(serviceItem.getCategoryType());
        vo.setName(serviceItem.getName());
        vo.setCoverImage(serviceItem.getCoverImage());
        vo.setPrice(serviceItem.getPrice());
        vo.setOriginalPrice(serviceItem.getOriginalPrice());
        vo.setDuration(serviceItem.getDuration());
        vo.setServiceArea(serviceItem.getServiceArea());
        vo.setDescription(serviceItem.getDescription());
        vo.setDetails(serviceItem.getDetail());
        vo.setTags(splitCsv(serviceItem.getTags()));
        vo.setProcess(splitLines(serviceItem.getProcessText()));
        vo.setGuarantee(splitLines(serviceItem.getGuaranteeText()));
        vo.setPrecautions(splitLines(serviceItem.getPrecautionsText()));
        vo.setScore(serviceItem.getScore());
        vo.setSales(serviceItem.getSales());
        vo.setReviewStatus(serviceItem.getReviewStatus());
        vo.setSaleStatus(serviceItem.getSaleStatus());
        vo.setRejectReason(serviceItem.getRejectReason());
        List<ServiceOptionConfig> configs = serviceOptionConfigMapper.selectList(new LambdaQueryWrapper<ServiceOptionConfig>()
                .eq(ServiceOptionConfig::getServiceId, serviceItem.getId())
                .orderByAsc(ServiceOptionConfig::getSort, ServiceOptionConfig::getId));
        vo.setOptionConfig(toOptionConfigMap(configs));
        vo.setOptionConfigs(toOptionConfigDTOs(configs));
        vo.setCreateTime(serviceItem.getCreateTime());
        vo.setUpdateTime(serviceItem.getUpdateTime());
        return vo;
    }

    public MerchantOrderListVO toMerchantOrderListVO(Orders order) {
        MerchantOrderListVO vo = new MerchantOrderListVO();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setServiceName(order.getServiceName());
        vo.setServiceImage(order.getServiceImage());
        vo.setUserName(order.getUserName());
        vo.setUserPhone(order.getUserPhone());
        vo.setServiceAddress(order.getServiceAddress());
        vo.setAppointmentTime(order.getAppointmentTime());
        vo.setPayAmount(order.getPayAmount());
        vo.setPayType(order.getPayType());
        vo.setPayStatus(order.getPayStatus());
        vo.setOrderStatus(order.getOrderStatus());
        vo.setStatus(order.getOrderStatus());
        vo.setCreateTime(order.getCreateTime());
        return vo;
    }

    public MerchantOrderDetailVO toMerchantOrderDetailVO(Orders order) {
        MerchantOrderDetailVO vo = new MerchantOrderDetailVO();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setServiceName(order.getServiceName());
        vo.setServiceImage(order.getServiceImage());
        vo.setServiceCategory(order.getServiceCategory());
        vo.setUserName(order.getUserName());
        vo.setUserPhone(order.getUserPhone());
        vo.setServiceAddress(order.getServiceAddress());
        vo.setAppointmentTime(order.getAppointmentTime());
        vo.setRemark(order.getRemark());
        vo.setAmount(order.getAmount());
        vo.setCouponAmount(order.getCouponAmount());
        vo.setPayAmount(order.getPayAmount());
        vo.setPayType(order.getPayType());
        vo.setPayStatus(order.getPayStatus());
        vo.setOrderStatus(order.getOrderStatus());
        vo.setStatus(order.getOrderStatus());
        vo.setCreateTime(order.getCreateTime());
        vo.setPayTime(order.getPayTime());
        vo.setAcceptTime(order.getAcceptTime());
        vo.setFinishTime(order.getFinishTime());
        vo.setCancelTime(order.getCancelTime());
        vo.setServiceOptions(buildOrderOptionMap(order.getId()));
        Review review = reviewMapper.selectOne(new LambdaQueryWrapper<Review>()
                .eq(Review::getOrderId, order.getId())
                .last("limit 1"));
        vo.setReview(review == null ? null : toMerchantReviewVO(review));
        vo.setTimeline(buildTimeline(order, review));
        return vo;
    }

    public MerchantReviewVO toMerchantReviewVO(Review review) {
        MerchantReviewVO vo = new MerchantReviewVO();
        vo.setId(review.getId());
        vo.setServiceId(review.getServiceId());
        vo.setOrderNo(review.getOrderNo());
        vo.setServiceName(review.getServiceName());
        vo.setUserName(Integer.valueOf(1).equals(review.getAnonymous()) ? "匿名用户" : review.getUserName());
        vo.setScore(review.getScore());
        vo.setAttitudeScore(review.getAttitudeScore());
        vo.setQualityScore(review.getQualityScore());
        vo.setPunctualScore(review.getPunctualScore());
        vo.setContent(review.getContent());
        vo.setAnonymous(Integer.valueOf(1).equals(review.getAnonymous()));
        vo.setReply(review.getReply());
        vo.setReplyTime(review.getReplyTime());
        vo.setCreateTime(review.getCreateTime());
        return vo;
    }

    public MerchantCouponVO toMerchantCouponVO(Coupon coupon) {
        MerchantCouponVO vo = new MerchantCouponVO();
        vo.setId(coupon.getId());
        vo.setName(coupon.getName());
        vo.setAmount(coupon.getAmount());
        vo.setCondition(coupon.getConditionAmount());
        vo.setApplyCategory(coupon.getApplyCategory());
        vo.setApplyServices(resolveServiceNames(coupon.getApplyServiceIds(), coupon.getCreatorId()));
        vo.setStartTime(coupon.getStartTime());
        vo.setEndTime(coupon.getEndTime());
        vo.setTotalCount(coupon.getTotalCount());
        vo.setReceivedCount(coupon.getReceivedCount());
        vo.setUsedCount(coupon.getUsedCount());
        vo.setStatus(toFrontendSwitchStatus(coupon.getStatus()));
        vo.setInstruction(coupon.getInstruction());
        return vo;
    }

    public MerchantChatMessageVO toMerchantChatMessageVO(ChatMessage entity) {
        MerchantChatMessageVO vo = new MerchantChatMessageVO();
        vo.setId(entity.getId());
        vo.setUserId(entity.getUserId());
        vo.setMerchantId(entity.getMerchantId());
        vo.setShopId(entity.getShopId());
        vo.setFromRole(entity.getFromRole());
        vo.setContent(entity.getContent());
        vo.setReadStatus(entity.getReadStatus());
        vo.setCreateTime(entity.getCreateTime());
        return vo;
    }

    public Map<String, Object> buildMerchantOptions(Long merchantId) {
        List<Map<String, Object>> categories = serviceCategoryMapper.selectList(new LambdaQueryWrapper<ServiceCategory>()
                        .eq(ServiceCategory::getStatus, "enabled")
                        .orderByAsc(ServiceCategory::getSort))
                .stream()
                .map(item -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("value", item.getCode());
                    map.put("label", item.getName());
                    map.put("id", item.getId());
                    return map;
                })
                .toList();

        List<String> serviceNames = serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                        .eq(ServiceItem::getMerchantId, merchantId)
                        .orderByDesc(ServiceItem::getUpdateTime))
                .stream()
                .map(ServiceItem::getName)
                .distinct()
                .toList();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("serviceNames", serviceNames);
        result.put("serviceCategories", categories);
        return result;
    }

    public void replaceOptionConfigs(Long serviceId,
                                     String categoryType,
                                     Map<String, Object> optionConfig,
                                     List<ServiceOptionConfigDTO> optionConfigs) {
        serviceOptionConfigMapper.delete(new LambdaQueryWrapper<ServiceOptionConfig>()
                .eq(ServiceOptionConfig::getServiceId, serviceId));

        List<ServiceOptionConfig> entities = new ArrayList<>();
        if (optionConfigs != null && !optionConfigs.isEmpty()) {
            int sort = 1;
            for (ServiceOptionConfigDTO dto : optionConfigs) {
                if (StringUtils.isBlank(dto.getOptionKey())) {
                    continue;
                }
                ServiceOptionConfig entity = new ServiceOptionConfig();
                entity.setServiceId(serviceId);
                entity.setCategoryType(categoryType);
                entity.setOptionKey(dto.getOptionKey());
                entity.setOptionLabel(StringUtils.defaultIfBlank(dto.getOptionLabel(), dto.getOptionKey()));
                entity.setOptionType(StringUtils.defaultIfBlank(dto.getOptionType(), "input"));
                entity.setOptionValues(dto.getOptionValues());
                entity.setRequired(Boolean.TRUE.equals(dto.getRequired()) ? 1 : 0);
                entity.setSort(dto.getSort() == null ? sort : dto.getSort());
                entities.add(entity);
                sort++;
            }
        } else if (optionConfig != null && !optionConfig.isEmpty()) {
            List<OptionTemplate> templates = OPTION_TEMPLATES.getOrDefault(categoryType, Collections.emptyList());
            int sort = 1;
            for (OptionTemplate template : templates) {
                if (!optionConfig.containsKey(template.key)) {
                    continue;
                }
                Object raw = optionConfig.get(template.key);
                if (raw == null || StringUtils.isBlank(String.valueOf(raw))) {
                    continue;
                }
                ServiceOptionConfig entity = new ServiceOptionConfig();
                entity.setServiceId(serviceId);
                entity.setCategoryType(categoryType);
                entity.setOptionKey(template.key);
                entity.setOptionLabel(template.label);
                entity.setOptionType(template.type);
                entity.setOptionValues(raw instanceof Collection<?> collection ? joinCsv(collection) : String.valueOf(raw));
                entity.setRequired(template.required ? 1 : 0);
                entity.setSort(sort++);
                entities.add(entity);
            }
        }

        entities.forEach(serviceOptionConfigMapper::insert);
    }

    public Map<String, Object> toOptionConfigMap(List<ServiceOptionConfig> configs) {
        Map<String, Object> result = new LinkedHashMap<>();
        for (ServiceOptionConfig config : configs) {
            if (StringUtils.isBlank(config.getOptionValues())) {
                result.put(config.getOptionKey(), "");
                continue;
            }
            List<String> values = splitCsv(config.getOptionValues());
            result.put(config.getOptionKey(), values.size() <= 1 ? values.get(0) : values);
        }
        return result;
    }

    public List<ServiceOptionConfigDTO> toOptionConfigDTOs(List<ServiceOptionConfig> configs) {
        return configs.stream().map(config -> {
            ServiceOptionConfigDTO dto = new ServiceOptionConfigDTO();
            dto.setOptionKey(config.getOptionKey());
            dto.setOptionLabel(config.getOptionLabel());
            dto.setOptionType(config.getOptionType());
            dto.setOptionValues(config.getOptionValues());
            dto.setRequired(Integer.valueOf(1).equals(config.getRequired()));
            dto.setSort(config.getSort());
            return dto;
        }).toList();
    }

    public Map<String, Object> buildOrderOptionMap(Long orderId) {
        Map<String, Object> result = new LinkedHashMap<>();
        List<OrderOption> options = orderOptionMapper.selectList(new LambdaQueryWrapper<OrderOption>()
                .eq(OrderOption::getOrderId, orderId)
                .orderByAsc(OrderOption::getId));
        for (OrderOption option : options) {
            result.put(option.getOptionKey(), option.getOptionValue());
        }
        return result;
    }

    public List<Map<String, Object>> buildTimeline(Orders order, Review review) {
        List<Map<String, Object>> timeline = new ArrayList<>();
        timeline.add(timelineItem("用户下单", order.getCreateTime(), true));
        timeline.add(timelineItem("支付成功", order.getPayTime(), order.getPayTime() != null));
        timeline.add(timelineItem("商家接单", order.getAcceptTime(), order.getAcceptTime() != null));
        timeline.add(timelineItem("服务中", order.getAcceptTime(),
                Set.of(Constants.ORDER_IN_SERVICE, Constants.ORDER_PENDING_REVIEW, Constants.ORDER_REVIEWED,
                        Constants.ORDER_REFUNDING, Constants.ORDER_REFUNDED).contains(order.getOrderStatus())));
        timeline.add(timelineItem("服务完成", order.getFinishTime(), order.getFinishTime() != null));
        timeline.add(timelineItem("用户评价", review == null ? null : review.getCreateTime(), review != null));
        return timeline;
    }

    public String normalizeShopStatus(String status) {
        if ("paused".equals(status) || Constants.SHOP_STATUS_CLOSED.equals(status)) {
            return Constants.SHOP_STATUS_CLOSED;
        }
        if (Constants.SHOP_STATUS_DISABLED.equals(status)) {
            return Constants.SHOP_STATUS_DISABLED;
        }
        return Constants.SHOP_STATUS_OPEN;
    }

    public String toFrontendShopStatus(String status) {
        return Constants.SHOP_STATUS_CLOSED.equals(status) ? "paused" : status;
    }

    public String toFrontendSwitchStatus(String status) {
        if (Constants.COUPON_STATUS_ENABLED.equals(status)) {
            return "active";
        }
        if (Constants.COUPON_STATUS_EXPIRED.equals(status)) {
            return "ended";
        }
        return "disabled";
    }

    public String resolveServiceDisplayStatus(ServiceItem serviceItem) {
        if (Constants.SERVICE_REVIEW_DRAFT.equals(serviceItem.getReviewStatus())) {
            return Constants.SERVICE_REVIEW_DRAFT;
        }
        if (Constants.SERVICE_REVIEW_PENDING.equals(serviceItem.getReviewStatus())) {
            return Constants.SERVICE_REVIEW_PENDING;
        }
        if (Constants.SERVICE_REVIEW_REJECTED.equals(serviceItem.getReviewStatus())) {
            return Constants.SERVICE_REVIEW_REJECTED;
        }
        return Constants.SERVICE_SALE_ONLINE.equals(serviceItem.getSaleStatus())
                ? Constants.SERVICE_SALE_ONLINE
                : Constants.SERVICE_SALE_OFFLINE;
    }

    public List<String> splitCsv(String value) {
        if (StringUtils.isBlank(value)) {
            return Collections.emptyList();
        }
        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(StringUtils::isNotBlank)
                .toList();
    }

    public String joinCsv(Collection<?> values) {
        if (values == null || values.isEmpty()) {
            return null;
        }
        return values.stream()
                .filter(Objects::nonNull)
                .map(Object::toString)
                .map(String::trim)
                .filter(StringUtils::isNotBlank)
                .collect(Collectors.joining(","));
    }

    public List<String> splitLines(String value) {
        if (StringUtils.isBlank(value)) {
            return Collections.emptyList();
        }
        return Arrays.stream(value.split("\\r?\\n"))
                .map(String::trim)
                .filter(StringUtils::isNotBlank)
                .toList();
    }

    public String joinLines(List<String> values) {
        if (values == null || values.isEmpty()) {
            return null;
        }
        return values.stream()
                .map(StringUtils::trimToEmpty)
                .filter(StringUtils::isNotBlank)
                .collect(Collectors.joining("\n"));
    }

    public String resolveServiceIds(List<String> applyServices, Long merchantId) {
        if (applyServices == null || applyServices.isEmpty()) {
            return null;
        }
        List<ServiceItem> services = serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                .eq(ServiceItem::getMerchantId, merchantId));
        Map<String, Long> byName = services.stream()
                .collect(Collectors.toMap(ServiceItem::getName, ServiceItem::getId, (a, b) -> a));
        Set<String> ids = new LinkedHashSet<>();
        for (String item : applyServices) {
            if (StringUtils.isBlank(item)) {
                continue;
            }
            String trimmed = item.trim();
            if (trimmed.matches("\\d+")) {
                ids.add(trimmed);
                continue;
            }
            Long serviceId = byName.get(trimmed);
            if (serviceId != null) {
                ids.add(String.valueOf(serviceId));
            }
        }
        return ids.isEmpty() ? null : String.join(",", ids);
    }

    public List<String> resolveServiceNames(String serviceIds, Long merchantId) {
        List<String> ids = splitCsv(serviceIds);
        if (ids.isEmpty()) {
            return Collections.emptyList();
        }
        List<ServiceItem> services = serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                .eq(ServiceItem::getMerchantId, merchantId)
                .in(ServiceItem::getId, ids.stream().map(Long::valueOf).toList()));
        Map<Long, String> nameMap = services.stream()
                .collect(Collectors.toMap(ServiceItem::getId, ServiceItem::getName, (a, b) -> a));
        List<String> names = new ArrayList<>();
        for (String id : ids) {
            String name = nameMap.get(Long.valueOf(id));
            if (StringUtils.isNotBlank(name)) {
                names.add(name);
            }
        }
        return names;
    }

    public void refreshServiceScore(Long serviceId) {
        List<Review> reviews = reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                .eq(Review::getServiceId, serviceId)
                .eq(Review::getStatus, Constants.REVIEW_STATUS_NORMAL));
        ServiceItem serviceItem = serviceItemMapper.selectById(serviceId);
        if (serviceItem == null) {
            return;
        }
        BigDecimal score = reviews.isEmpty()
                ? BigDecimal.ZERO
                : BigDecimal.valueOf(reviews.stream().mapToInt(Review::getScore).average().orElse(0D))
                .setScale(1, RoundingMode.HALF_UP);
        serviceItem.setScore(score);
        serviceItemMapper.updateById(serviceItem);
    }

    public void refreshShopScore(Long shopId) {
        List<Review> reviews = reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                .eq(Review::getShopId, shopId)
                .eq(Review::getStatus, Constants.REVIEW_STATUS_NORMAL));
        Shop shop = shopMapper.selectById(shopId);
        if (shop == null) {
            return;
        }
        BigDecimal score = reviews.isEmpty()
                ? BigDecimal.ZERO
                : BigDecimal.valueOf(reviews.stream().mapToInt(Review::getScore).average().orElse(0D))
                .setScale(1, RoundingMode.HALF_UP);
        shop.setScore(score);
        shopMapper.updateById(shop);
    }

    public PaymentRecord getOrderPaymentRecord(Long orderId) {
        return paymentRecordMapper.selectOne(new LambdaQueryWrapper<PaymentRecord>()
                .eq(PaymentRecord::getOrderId, orderId)
                .last("limit 1"));
    }

    private Map<String, Object> timelineItem(String title, LocalDateTime time, boolean done) {
        Map<String, Object> item = new LinkedHashMap<>();
        item.put("title", title);
        item.put("time", time);
        item.put("done", done);
        return item;
    }

    private static Map<String, List<OptionTemplate>> buildOptionTemplates() {
        Map<String, List<OptionTemplate>> map = new LinkedHashMap<>();
        map.put("cleaning", List.of(
                new OptionTemplate("cleanType", "清洁类型", "select", true),
                new OptionTemplate("houseArea", "房屋面积", "select", true),
                new OptionTemplate("supportGlass", "是否支持擦玻璃", "radio", false),
                new OptionTemplate("supportKitchen", "是否支持厨房深度清洁", "radio", false)
        ));
        map.put("appliance_cleaning", List.of(
                new OptionTemplate("applianceType", "家电类型", "select", true),
                new OptionTemplate("cleanCount", "清洗数量", "select", true),
                new OptionTemplate("supportDisassembly", "是否支持拆机清洗", "radio", false)
        ));
        map.put("repair", List.of(
                new OptionTemplate("repairType", "维修类型", "select", true),
                new OptionTemplate("faultDesc", "故障描述", "textarea", true),
                new OptionTemplate("urgency", "紧急程度", "select", false)
        ));
        map.put("moving", List.of(
                new OptionTemplate("movingType", "搬家类型", "select", true),
                new OptionTemplate("hasElevator", "是否有电梯", "radio", true),
                new OptionTemplate("floorLevel", "搬运楼层", "input", true)
        ));
        map.put("maternity", List.of(
                new OptionTemplate("serviceType", "服务类型", "select", true),
                new OptionTemplate("serviceCycle", "服务周期", "select", true),
                new OptionTemplate("babyMonthAge", "宝宝月龄", "select", false)
        ));
        map.put("pipe", List.of(
                new OptionTemplate("pipePosition", "疏通位置", "select", true),
                new OptionTemplate("blockLevel", "堵塞程度", "select", true),
                new OptionTemplate("urgency", "紧急程度", "select", false)
        ));
        map.put("installation", List.of(
                new OptionTemplate("installationType", "安装类型", "select", true),
                new OptionTemplate("installCount", "安装数量", "select", true),
                new OptionTemplate("needDrill", "是否打孔", "radio", false)
        ));
        map.put("elderly_care", List.of(
                new OptionTemplate("careType", "陪护类型", "select", true),
                new OptionTemplate("serviceDuration", "服务时长", "select", true),
                new OptionTemplate("supportCooking", "是否做饭", "radio", false),
                new OptionTemplate("supportMedical", "是否陪同就医", "radio", false)
        ));
        return map;
    }

    private static class OptionTemplate {
        private final String key;
        private final String label;
        private final String type;
        private final boolean required;

        private OptionTemplate(String key, String label, String type, boolean required) {
            this.key = key;
            this.label = label;
            this.type = type;
            this.required = required;
        }
    }
}
