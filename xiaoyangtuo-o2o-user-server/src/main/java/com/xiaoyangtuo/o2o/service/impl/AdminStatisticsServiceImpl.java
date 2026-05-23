package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.entity.FinanceRecord;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.MerchantApply;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.RefundRecord;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.entity.ServiceCategory;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.mapper.FinanceRecordMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantApplyMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.RefundRecordMapper;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceCategoryMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.mapper.UserMapper;
import com.xiaoyangtuo.o2o.service.AdminStatisticsService;
import com.xiaoyangtuo.o2o.vo.AdminDashboardVO;
import com.xiaoyangtuo.o2o.vo.AdminStatisticsVO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminStatisticsServiceImpl implements AdminStatisticsService {

    private final UserMapper userMapper;
    private final MerchantMapper merchantMapper;
    private final MerchantApplyMapper merchantApplyMapper;
    private final ShopMapper shopMapper;
    private final ServiceItemMapper serviceItemMapper;
    private final ServiceCategoryMapper serviceCategoryMapper;
    private final OrdersMapper ordersMapper;
    private final ReviewMapper reviewMapper;
    private final FinanceRecordMapper financeRecordMapper;
    private final RefundRecordMapper refundRecordMapper;
    private final AdminDataSupport adminDataSupport;

    public AdminStatisticsServiceImpl(UserMapper userMapper,
                                       MerchantMapper merchantMapper,
                                       MerchantApplyMapper merchantApplyMapper,
                                       ShopMapper shopMapper,
                                       ServiceItemMapper serviceItemMapper,
                                       ServiceCategoryMapper serviceCategoryMapper,
                                       OrdersMapper ordersMapper,
                                       ReviewMapper reviewMapper,
                                       FinanceRecordMapper financeRecordMapper,
                                       RefundRecordMapper refundRecordMapper,
                                       AdminDataSupport adminDataSupport) {
        this.userMapper = userMapper;
        this.merchantMapper = merchantMapper;
        this.merchantApplyMapper = merchantApplyMapper;
        this.shopMapper = shopMapper;
        this.serviceItemMapper = serviceItemMapper;
        this.serviceCategoryMapper = serviceCategoryMapper;
        this.ordersMapper = ordersMapper;
        this.reviewMapper = reviewMapper;
        this.financeRecordMapper = financeRecordMapper;
        this.refundRecordMapper = refundRecordMapper;
        this.adminDataSupport = adminDataSupport;
    }

    @Override
    public AdminDashboardVO dashboardOverview() {
        List<User> users = adminDataSupport.allUsers();
        List<Merchant> merchants = adminDataSupport.allMerchants();
        List<Shop> shops = adminDataSupport.allShops();
        List<ServiceItem> services = adminDataSupport.allServices();
        List<Orders> orders = adminDataSupport.allOrders();
        List<Review> reviews = adminDataSupport.allReviews();
        List<FinanceRecord> finances = adminDataSupport.allFinanceRecords();

        LocalDate today = LocalDate.now();
        long todayOrderCount = orders.stream().filter(o -> o.getCreateTime() != null && o.getCreateTime().toLocalDate().equals(today)).count();
        BigDecimal todayPayAmount = finances.stream()
                .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                .filter(f -> f.getCreateTime() != null && f.getCreateTime().toLocalDate().equals(today))
                .map(f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long pendingMerchantCount = merchantApplyMapper.selectCount(new LambdaQueryWrapper<MerchantApply>()
                .eq(MerchantApply::getApplyStatus, Constants.MERCHANT_APPLY_PENDING));
        long pendingServiceCount = serviceItemMapper.selectCount(new LambdaQueryWrapper<ServiceItem>()
                .eq(ServiceItem::getReviewStatus, Constants.SERVICE_REVIEW_PENDING));
        long pendingRefundCount = refundRecordMapper.selectCount(new LambdaQueryWrapper<RefundRecord>()
                .eq(RefundRecord::getRefundStatus, Constants.REFUND_STATUS_PENDING));
        long lowScoreReviewCount = reviews.stream().filter(r -> r.getScore() != null && r.getScore() <= 2).count();

        AdminDashboardVO vo = new AdminDashboardVO();
        vo.setUserCount((long) users.size());
        vo.setMerchantCount((long) merchants.size());
        vo.setShopCount((long) shops.size());
        vo.setServiceCount((long) services.size());
        vo.setOrderCount((long) orders.size());
        vo.setTodayOrderCount(todayOrderCount);
        vo.setTodayPayAmount(todayPayAmount);
        vo.setPendingMerchantCount(pendingMerchantCount);
        vo.setPendingServiceCount(pendingServiceCount);
        vo.setPendingRefundCount(pendingRefundCount);
        vo.setLowScoreReviewCount(lowScoreReviewCount);

        vo.setTotalUsers((long) users.size());
        vo.setTotalMerchants((long) merchants.size());
        vo.setTotalServices((long) services.size());
        vo.setTotalOrders((long) orders.size());
        vo.setTodayOrders(todayOrderCount);
        vo.setTodayRevenue(todayPayAmount);
        vo.setRefundingCount(pendingRefundCount);
        vo.setLowScoreCount(lowScoreReviewCount);
        return vo;
    }

    @Override
    public AdminDashboardVO dashboardCharts() {
        AdminDashboardVO vo = new AdminDashboardVO();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM");

        List<Orders> allOrders = adminDataSupport.allOrders();
        List<User> allUsers = adminDataSupport.allUsers();
        List<FinanceRecord> allFinances = adminDataSupport.allFinanceRecords();
        List<ServiceCategory> categories = serviceCategoryMapper.selectList(new LambdaQueryWrapper<ServiceCategory>());

        vo.setOrderTrend(buildOrderTrend(allOrders, fmt));
        vo.setRevenueTrend(buildRevenueTrend(allFinances, fmt));
        vo.setUserGrowth(buildUserGrowth(allUsers, fmt));
        vo.setMerchantGrowth(buildMerchantGrowth(fmt));
        vo.setServiceCategoryPercent(buildCategoryPercent(categories));
        vo.setOrderStatusPercent(buildOrderStatusPercent(allOrders));
        return vo;
    }

    @Override
    public AdminStatisticsVO overview() {
        List<User> users = adminDataSupport.allUsers();
        List<Merchant> merchants = adminDataSupport.allMerchants();
        List<Shop> shops = adminDataSupport.allShops();
        List<ServiceItem> services = adminDataSupport.allServices();
        List<Orders> orders = adminDataSupport.allOrders();
        List<Review> reviews = adminDataSupport.allReviews();
        List<FinanceRecord> finances = adminDataSupport.allFinanceRecords();

        LocalDate today = LocalDate.now();
        long todayOrderCount = orders.stream().filter(o -> o.getCreateTime() != null && o.getCreateTime().toLocalDate().equals(today)).count();
        BigDecimal todayPayAmount = finances.stream()
                .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                .filter(f -> f.getCreateTime() != null && f.getCreateTime().toLocalDate().equals(today))
                .map(f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long pendingMerchantCount = merchantApplyMapper.selectCount(new LambdaQueryWrapper<MerchantApply>()
                .eq(MerchantApply::getApplyStatus, Constants.MERCHANT_APPLY_PENDING));
        long pendingServiceCount = serviceItemMapper.selectCount(new LambdaQueryWrapper<ServiceItem>()
                .eq(ServiceItem::getReviewStatus, Constants.SERVICE_REVIEW_PENDING));
        long pendingRefundCount = refundRecordMapper.selectCount(new LambdaQueryWrapper<RefundRecord>()
                .eq(RefundRecord::getRefundStatus, Constants.REFUND_STATUS_PENDING));
        long lowScoreReviewCount = reviews.stream().filter(r -> r.getScore() != null && r.getScore() <= 2).count();

        AdminStatisticsVO vo = new AdminStatisticsVO();
        vo.setUserCount((long) users.size());
        vo.setMerchantCount((long) merchants.size());
        vo.setShopCount((long) shops.size());
        vo.setServiceCount((long) services.size());
        vo.setOrderCount((long) orders.size());
        vo.setTodayOrderCount(todayOrderCount);
        vo.setTodayPayAmount(todayPayAmount);
        vo.setPendingMerchantCount(pendingMerchantCount);
        vo.setPendingServiceCount(pendingServiceCount);
        vo.setPendingRefundCount(pendingRefundCount);
        vo.setReviewCount((long) reviews.size());
        vo.setLowScoreReviewCount(lowScoreReviewCount);
        return vo;
    }

    @Override
    public AdminStatisticsVO charts() {
        AdminStatisticsVO vo = new AdminStatisticsVO();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM");

        List<User> allUsers = adminDataSupport.allUsers();
        List<Orders> allOrders = adminDataSupport.allOrders();
        List<FinanceRecord> allFinances = adminDataSupport.allFinanceRecords();
        List<Review> allReviews = adminDataSupport.allReviews();
        List<ServiceCategory> categories = serviceCategoryMapper.selectList(new LambdaQueryWrapper<ServiceCategory>());

        vo.setUserGrowthTrend(buildUserGrowth(allUsers, fmt));
        vo.setMerchantGrowthTrend(buildMerchantGrowth(fmt));
        vo.setOrderTrend(buildOrderTrend(allOrders, fmt));
        vo.setRevenueTrend(buildRevenueTrend(allFinances, fmt));
        vo.setServiceCategoryPercent(buildCategoryPercent(categories));
        vo.setOrderStatusPercent(buildOrderStatusPercent(allOrders));
        vo.setReviewScorePercent(buildReviewScorePercent(allReviews));
        return vo;
    }

    private List<Map<String, Object>> buildOrderTrend(List<Orders> orders, DateTimeFormatter fmt) {
        List<Map<String, Object>> trend = new ArrayList<>();
        YearMonth now = YearMonth.now();
        for (int i = 5; i >= 0; i--) {
            YearMonth ym = now.minusMonths(i);
            long count = orders.stream()
                    .filter(o -> o.getCreateTime() != null && YearMonth.from(o.getCreateTime()).equals(ym))
                    .count();
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("date", ym.format(fmt));
            item.put("value", count);
            trend.add(item);
        }
        return trend;
    }

    private List<Map<String, Object>> buildRevenueTrend(List<FinanceRecord> finances, DateTimeFormatter fmt) {
        List<Map<String, Object>> trend = new ArrayList<>();
        YearMonth now = YearMonth.now();
        for (int i = 5; i >= 0; i--) {
            YearMonth ym = now.minusMonths(i);
            BigDecimal amount = finances.stream()
                    .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                    .filter(f -> f.getCreateTime() != null && YearMonth.from(f.getCreateTime()).equals(ym))
                    .map(f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("date", ym.format(fmt));
            item.put("value", amount);
            trend.add(item);
        }
        return trend;
    }

    private List<Map<String, Object>> buildUserGrowth(List<User> users, DateTimeFormatter fmt) {
        List<Map<String, Object>> trend = new ArrayList<>();
        YearMonth now = YearMonth.now();
        for (int i = 5; i >= 0; i--) {
            YearMonth ym = now.minusMonths(i);
            long count = users.stream()
                    .filter(u -> u.getCreateTime() != null && YearMonth.from(u.getCreateTime()).equals(ym))
                    .count();
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("date", ym.format(fmt));
            item.put("value", count);
            trend.add(item);
        }
        return trend;
    }

    private List<Map<String, Object>> buildMerchantGrowth(DateTimeFormatter fmt) {
        List<Merchant> merchants = adminDataSupport.allMerchants();
        List<Map<String, Object>> trend = new ArrayList<>();
        YearMonth now = YearMonth.now();
        for (int i = 5; i >= 0; i--) {
            YearMonth ym = now.minusMonths(i);
            long count = merchants.stream()
                    .filter(m -> m.getCreateTime() != null && YearMonth.from(m.getCreateTime()).equals(ym))
                    .count();
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("date", ym.format(fmt));
            item.put("value", count);
            trend.add(item);
        }
        return trend;
    }

    private List<Map<String, Object>> buildCategoryPercent(List<ServiceCategory> categories) {
        List<ServiceItem> services = adminDataSupport.allServices();
        return categories.stream().map(cat -> {
            long count = services.stream().filter(s -> cat.getId().equals(s.getCategoryId())).count();
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("name", cat.getName());
            item.put("code", cat.getCode());
            item.put("value", count);
            item.put("percent", services.isEmpty() ? 0 : Math.round(count * 100.0 / services.size()));
            return item;
        }).filter(m -> (long) m.get("value") > 0).toList();
    }

    private List<Map<String, Object>> buildOrderStatusPercent(List<Orders> orders) {
        Map<String, Long> grouped = orders.stream()
                .collect(Collectors.groupingBy(Orders::getOrderStatus, Collectors.counting()));
        return grouped.entrySet().stream().map(e -> {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("status", e.getKey());
            item.put("statusText", adminDataSupport.orderStatusText(e.getKey()));
            item.put("count", e.getValue());
            item.put("percent", orders.isEmpty() ? 0 : Math.round(e.getValue() * 100.0 / orders.size()));
            return item;
        }).toList();
    }

    private List<Map<String, Object>> buildReviewScorePercent(List<Review> reviews) {
        Map<Integer, Long> grouped = reviews.stream()
                .filter(r -> r.getScore() != null)
                .collect(Collectors.groupingBy(Review::getScore, Collectors.counting()));
        long total = grouped.values().stream().mapToLong(Long::longValue).sum();
        return grouped.entrySet().stream().map(e -> {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("score", e.getKey());
            item.put("count", e.getValue());
            item.put("percent", total == 0 ? 0 : Math.round(e.getValue() * 100.0 / total));
            return item;
        }).toList();
    }
}
