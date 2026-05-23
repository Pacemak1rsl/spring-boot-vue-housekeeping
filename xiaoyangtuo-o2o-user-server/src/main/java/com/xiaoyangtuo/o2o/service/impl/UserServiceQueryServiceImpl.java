package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.entity.Coupon;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.entity.ServiceCategory;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.ServiceOptionConfig;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.CouponMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceCategoryMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceOptionConfigMapper;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.service.UserServiceQueryService;
import com.xiaoyangtuo.o2o.vo.CategoryVO;
import com.xiaoyangtuo.o2o.vo.CouponVO;
import com.xiaoyangtuo.o2o.vo.ReviewVO;
import com.xiaoyangtuo.o2o.vo.ServiceDetailVO;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class UserServiceQueryServiceImpl implements UserServiceQueryService {

    private final ServiceCategoryMapper serviceCategoryMapper;
    private final ShopMapper shopMapper;
    private final ServiceOptionConfigMapper serviceOptionConfigMapper;
    private final CouponMapper couponMapper;
    private final OrdersMapper ordersMapper;
    private final ReviewMapper reviewMapper;
    private final MerchantMapper merchantMapper;
    private final UserDataSupport userDataSupport;

    public UserServiceQueryServiceImpl(ServiceCategoryMapper serviceCategoryMapper,
                                       ShopMapper shopMapper,
                                       ServiceOptionConfigMapper serviceOptionConfigMapper,
                                       CouponMapper couponMapper,
                                       OrdersMapper ordersMapper,
                                       ReviewMapper reviewMapper,
                                       MerchantMapper merchantMapper,
                                       UserDataSupport userDataSupport) {
        this.serviceCategoryMapper = serviceCategoryMapper;
        this.shopMapper = shopMapper;
        this.serviceOptionConfigMapper = serviceOptionConfigMapper;
        this.couponMapper = couponMapper;
        this.ordersMapper = ordersMapper;
        this.reviewMapper = reviewMapper;
        this.merchantMapper = merchantMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    public Map<String, Object> getHomeData() {
        List<ServiceItem> visibleServices = userDataSupport.listVisibleServices();

        List<ServiceListVO> hotServices = visibleServices.stream()
                .sorted(Comparator.comparing(ServiceItem::getSales).reversed())
                .limit(4)
                .map(userDataSupport::toServiceListVO)
                .toList();

        List<ServiceListVO> recommendServices = visibleServices.stream()
                .sorted(Comparator.comparing(ServiceItem::getScore).reversed())
                .limit(4)
                .map(userDataSupport::toServiceListVO)
                .toList();

        List<Map<String, Object>> shops = shopMapper.selectList(new LambdaQueryWrapper<Shop>()
                        .eq(Shop::getStatus, "open")
                        .orderByDesc(Shop::getScore)
                        .last("limit 3"))
                .stream()
                .map(shop -> {
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("id", shop.getId());
                    item.put("shopName", shop.getShopName());
                    item.put("coverImage", shop.getCover());
                    item.put("score", shop.getScore());
                    item.put("serviceArea", shop.getServiceArea());
                    item.put("status", "营业中");
                    item.put("mainServices", shop.getMainServices());
                    return item;
                })
                .toList();

        List<Map<String, Object>> couponCards = couponMapper.selectList(new LambdaQueryWrapper<Coupon>()
                        .eq(Coupon::getStatus, "enabled")
                        .ge(Coupon::getEndTime, LocalDateTime.now())
                        .orderByDesc(Coupon::getAmount)
                        .last("limit 3"))
                .stream()
                .map(coupon -> {
                    CouponVO vo = userDataSupport.toCouponVO(coupon, null);
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("id", vo.getId());
                    item.put("amount", vo.getAmount());
                    item.put("title", vo.getName());
                    item.put("threshold", vo.getConditionAmount());
                    item.put("serviceScope", "all".equals(vo.getApplyCategory()) ? "全平台服务" : vo.getApplyCategory());
                    item.put("validStart", vo.getStartTime().toLocalDate().toString());
                    item.put("validEnd", vo.getEndTime().toLocalDate().toString());
                    return item;
                })
                .toList();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("banners", buildBanners(visibleServices));
        result.put("hotKeywords", List.of("深度保洁", "空调清洗", "同城搬家", "老人陪护"));
        result.put("categories", getCategories());
        result.put("hotServices", hotServices.stream().map(this::toServiceCardMap).toList());
        result.put("recommendServices", recommendServices.stream().map(this::toServiceCardMap).toList());
        result.put("shops", shops);
        result.put("coupons", couponCards);
        result.put("guarantees", List.of(
                guarantee("认证商家", "平台审核商家资质与服务人员信息"),
                guarantee("价格透明", "先报价后服务，价格公开可查"),
                guarantee("准时上门", "预约时段清晰，逾期可申请协调"),
                guarantee("售后保障", "平台协助处理服务争议")
        ));
        result.put("platformStats", buildPlatformStats());
        return result;
    }

    @Override
    public List<CategoryVO> getCategories() {
        return serviceCategoryMapper.selectList(new LambdaQueryWrapper<ServiceCategory>()
                        .eq(ServiceCategory::getStatus, "enabled")
                        .orderByAsc(ServiceCategory::getSort))
                .stream()
                .map(userDataSupport::toCategoryVO)
                .toList();
    }

    @Override
    public PageResult<ServiceListVO> getServices(String keyword,
                                                 Long categoryId,
                                                 BigDecimal minPrice,
                                                 BigDecimal maxPrice,
                                                 BigDecimal score,
                                                 BigDecimal distance,
                                                 String sort,
                                                 long page,
                                                 long size) {
        List<ServiceListVO> records = userDataSupport.listVisibleServices().stream()
                .filter(item -> StringUtils.isBlank(keyword) || item.getName().contains(keyword))
                .filter(item -> categoryId == null || categoryId.equals(item.getCategoryId()))
                .filter(item -> minPrice == null || item.getPrice().compareTo(minPrice) >= 0)
                .filter(item -> maxPrice == null || item.getPrice().compareTo(maxPrice) <= 0)
                .filter(item -> score == null || item.getScore().compareTo(score) >= 0)
                .filter(item -> distance == null || item.getDistance().compareTo(distance) <= 0)
                .sorted(buildServiceComparator(sort))
                .map(userDataSupport::toServiceListVO)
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
    public ServiceDetailVO getServiceDetail(Long serviceId) {
        ServiceItem serviceItem = userDataSupport.requireService(serviceId);
        Shop shop = userDataSupport.requireShop(serviceItem.getShopId());
        userDataSupport.validateServiceAvailableForUser(serviceItem, shop, userDataSupport.requireMerchant(serviceItem.getMerchantId()));

        ServiceDetailVO vo = new ServiceDetailVO();
        vo.setServiceInfo(userDataSupport.toServiceInfoMap(serviceItem, shop, userDataSupport.requireMerchant(serviceItem.getMerchantId())));
        vo.setShopInfo(userDataSupport.toShopSummaryMap(shop, userDataSupport.requireMerchant(serviceItem.getMerchantId())));
        vo.setOptionConfigs(serviceOptionConfigMapper.selectList(new LambdaQueryWrapper<ServiceOptionConfig>()
                        .eq(ServiceOptionConfig::getServiceId, serviceId)
                        .orderByAsc(ServiceOptionConfig::getSort))
                .stream()
                .map(item -> {
                    Map<String, Object> config = new LinkedHashMap<>();
                    config.put("optionKey", item.getOptionKey());
                    config.put("optionLabel", item.getOptionLabel());
                    config.put("optionType", item.getOptionType());
                    config.put("required", Integer.valueOf(1).equals(item.getRequired()));
                    config.put("optionValues", userDataSupport.splitCsv(item.getOptionValues()));
                    return config;
                })
                .toList());
        vo.setReviews(getServiceReviews(serviceId));
        return vo;
    }

    @Override
    public List<ReviewVO> getServiceReviews(Long serviceId) {
        return userDataSupport.serviceReviews(serviceId);
    }

    private Comparator<ServiceItem> buildServiceComparator(String sort) {
        if ("price_asc".equals(sort)) {
            return Comparator.comparing(ServiceItem::getPrice);
        }
        if ("price_desc".equals(sort)) {
            return Comparator.comparing(ServiceItem::getPrice).reversed();
        }
        if ("sales_desc".equals(sort)) {
            return Comparator.comparing(ServiceItem::getSales).reversed();
        }
        if ("score_desc".equals(sort)) {
            return Comparator.comparing(ServiceItem::getScore).reversed();
        }
        if ("distance_asc".equals(sort)) {
            return Comparator.comparing(ServiceItem::getDistance);
        }
        return Comparator.comparing(ServiceItem::getSales).reversed();
    }

    private Map<String, Object> toServiceCardMap(ServiceListVO vo) {
        Map<String, Object> item = new LinkedHashMap<>();
        item.put("id", vo.getId());
        item.put("serviceName", vo.getName());
        item.put("coverImage", vo.getCoverImage());
        item.put("description", vo.getDescription());
        item.put("score", vo.getScore());
        item.put("sales", vo.getSales());
        item.put("distance", vo.getDistance());
        item.put("tags", vo.getTags());
        item.put("price", vo.getPrice());
        item.put("originalPrice", vo.getOriginalPrice());
        item.put("categoryName", vo.getCategoryName());
        item.put("categoryType", vo.getCategoryType());
        item.put("shopName", vo.getShopName());
        return item;
    }

    private List<Map<String, Object>> buildBanners(List<ServiceItem> services) {
        return services.stream()
                .limit(3)
                .map(item -> {
                    Map<String, Object> banner = new LinkedHashMap<>();
                    banner.put("id", item.getId());
                    banner.put("title", item.getName());
                    banner.put("subtitle", item.getDescription());
                    banner.put("image", item.getCoverImage());
                    return banner;
                })
                .collect(Collectors.toList());
    }

    private Map<String, Object> guarantee(String title, String desc) {
        Map<String, Object> item = new LinkedHashMap<>();
        item.put("title", title);
        item.put("desc", desc);
        return item;
    }

    private Map<String, Object> buildPlatformStats() {
        LocalDate today = LocalDate.now();
        LocalDateTime todayStart = today.atStartOfDay();
        LocalDateTime todayEnd = today.plusDays(1).atStartOfDay();

        long todayOrders = ordersMapper.selectCount(new LambdaQueryWrapper<Orders>()
                .ge(Orders::getCreateTime, todayStart)
                .lt(Orders::getCreateTime, todayEnd));

        long totalReviews = reviewMapper.selectCount(new LambdaQueryWrapper<Review>()
                .eq(Review::getStatus, "normal"));
        long goodReviews = reviewMapper.selectCount(new LambdaQueryWrapper<Review>()
                .eq(Review::getStatus, "normal")
                .ge(Review::getScore, 4));
        String goodRate = totalReviews > 0
                ? BigDecimal.valueOf(goodReviews)
                .multiply(BigDecimal.valueOf(100))
                .divide(BigDecimal.valueOf(totalReviews), 0, RoundingMode.HALF_UP) + "%"
                : "100%";

        long certifiedMerchants = merchantMapper.selectCount(new LambdaQueryWrapper<Merchant>()
                .eq(Merchant::getAuditStatus, "approved")
                .eq(Merchant::getStatus, "normal"));

        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("todayOrders", todayOrders);
        stats.put("goodRate", goodRate);
        stats.put("certifiedMerchants", certifiedMerchants + "+");
        return stats;
    }
}
