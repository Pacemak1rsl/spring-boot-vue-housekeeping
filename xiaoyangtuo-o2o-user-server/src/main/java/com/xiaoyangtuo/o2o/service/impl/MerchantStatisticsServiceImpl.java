package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.service.MerchantStatisticsService;
import com.xiaoyangtuo.o2o.vo.MerchantDashboardVO;
import com.xiaoyangtuo.o2o.vo.MerchantStatisticsVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MerchantStatisticsServiceImpl implements MerchantStatisticsService {

    private final OrdersMapper ordersMapper;
    private final ServiceItemMapper serviceItemMapper;
    private final ReviewMapper reviewMapper;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantStatisticsServiceImpl(OrdersMapper ordersMapper,
                                         ServiceItemMapper serviceItemMapper,
                                         ReviewMapper reviewMapper,
                                         MerchantDataSupport merchantDataSupport) {
        this.ordersMapper = ordersMapper;
        this.serviceItemMapper = serviceItemMapper;
        this.reviewMapper = reviewMapper;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    public MerchantDashboardVO overview() {
        Long merchantId = merchantDataSupport.currentMerchantId();
        Shop shop = merchantDataSupport.requireCurrentShop();
        List<Orders> orders = getMerchantOrders(merchantId);
        List<ServiceItem> services = getMerchantServices(merchantId);
        List<Review> reviews = getMerchantReviews(merchantId);

        LocalDate today = LocalDate.now();
        YearMonth currentMonth = YearMonth.now();

        MerchantDashboardVO vo = new MerchantDashboardVO();
        vo.setTodayOrders((int) orders.stream()
                .filter(item -> item.getCreateTime() != null && item.getCreateTime().toLocalDate().isEqual(today))
                .count());
        vo.setPendingOrders((int) orders.stream()
                .filter(item -> Constants.ORDER_PENDING_ACCEPT.equals(item.getOrderStatus()) || Constants.ORDER_IN_SERVICE.equals(item.getOrderStatus()))
                .count());
        vo.setMonthRevenue(sumAmounts(orders.stream()
                .filter(this::isRevenueOrder)
                .filter(item -> item.getPayTime() != null && YearMonth.from(item.getPayTime()).equals(currentMonth))
                .toList()));
        vo.setOnlineServices((int) services.stream()
                .filter(item -> Constants.SERVICE_REVIEW_APPROVED.equals(item.getReviewStatus()) && Constants.SERVICE_SALE_ONLINE.equals(item.getSaleStatus()))
                .count());
        vo.setShopScore(defaultDecimal(shop.getScore()));
        vo.setTodayVisitors(0);
        vo.setTotalOrders(orders.size());
        vo.setTotalRevenue(sumAmounts(orders.stream().filter(this::isRevenueOrder).toList()));
        vo.setTotalReviews(reviews.size());
        vo.setOrderTrend(buildDailyCountTrend(orders, 7));
        vo.setServiceSalesRank(buildServiceSalesRank(services, 6));
        vo.setLatestOrders(orders.stream()
                .sorted(Comparator.comparing(Orders::getCreateTime, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .limit(5)
                .map(merchantDataSupport::toMerchantOrderListVO)
                .toList());
        vo.setLatestReviews(reviews.stream()
                .sorted(Comparator.comparing(Review::getCreateTime, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .limit(4)
                .map(merchantDataSupport::toMerchantReviewVO)
                .toList());
        return vo;
    }

    @Override
    public MerchantStatisticsVO charts() {
        Long merchantId = merchantDataSupport.currentMerchantId();
        Shop shop = merchantDataSupport.requireCurrentShop();
        List<Orders> orders = getMerchantOrders(merchantId);
        List<ServiceItem> services = getMerchantServices(merchantId);
        List<Review> reviews = getMerchantReviews(merchantId);

        MerchantStatisticsVO vo = new MerchantStatisticsVO();
        List<Orders> revenueOrders = orders.stream().filter(this::isRevenueOrder).toList();
        BigDecimal totalRevenue = sumAmounts(revenueOrders);
        int totalOrders = orders.size();
        vo.setTotalOrders(totalOrders);
        vo.setTotalRevenue(totalRevenue);
        vo.setAverageTicket(totalOrders == 0
                ? BigDecimal.ZERO
                : totalRevenue.divide(BigDecimal.valueOf(totalOrders), 2, RoundingMode.HALF_UP));
        vo.setOnlineServices((int) services.stream()
                .filter(item -> Constants.SERVICE_REVIEW_APPROVED.equals(item.getReviewStatus()) && Constants.SERVICE_SALE_ONLINE.equals(item.getSaleStatus()))
                .count());
        vo.setShopScore(defaultDecimal(shop.getScore()));
        vo.setRepurchaseRate(calculateRepurchaseRate(revenueOrders));
        vo.setOrderTrend(buildDailyCountTrend(orders, 7));
        vo.setRevenueTrend(buildDailyRevenueTrend(revenueOrders, 7));
        vo.setServiceSalesRank(buildServiceSalesRank(services, 8));
        vo.setOrderStatusPercent(buildOrderStatusPercent(orders));
        vo.setCategoryRevenuePercent(buildCategoryRevenuePercent(revenueOrders));
        return vo;
    }

    private List<Orders> getMerchantOrders(Long merchantId) {
        return ordersMapper.selectList(new LambdaQueryWrapper<Orders>()
                .eq(Orders::getMerchantId, merchantId));
    }

    private List<ServiceItem> getMerchantServices(Long merchantId) {
        return serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                .eq(ServiceItem::getMerchantId, merchantId));
    }

    private List<Review> getMerchantReviews(Long merchantId) {
        return reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                .eq(Review::getMerchantId, merchantId)
                .eq(Review::getStatus, Constants.REVIEW_STATUS_NORMAL));
    }

    private boolean isRevenueOrder(Orders order) {
        return order != null
                && order.getPayAmount() != null
                && (Constants.PAY_PAID.equals(order.getPayStatus())
                || Constants.PAY_REFUNDING.equals(order.getPayStatus())
                || Constants.PAY_REFUNDED.equals(order.getPayStatus()));
    }

    private BigDecimal sumAmounts(List<Orders> orders) {
        return orders.stream()
                .map(Orders::getPayAmount)
                .filter(amount -> amount != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal defaultDecimal(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }

    private Integer calculateRepurchaseRate(List<Orders> revenueOrders) {
        if (revenueOrders.isEmpty()) {
            return 0;
        }
        Map<Long, Long> userOrderCount = revenueOrders.stream()
                .collect(Collectors.groupingBy(Orders::getUserId, Collectors.counting()));
        long repurchaseUsers = userOrderCount.values().stream().filter(count -> count > 1).count();
        return BigDecimal.valueOf(repurchaseUsers * 100.0 / userOrderCount.size())
                .setScale(0, RoundingMode.HALF_UP)
                .intValue();
    }

    private List<Map<String, Object>> buildDailyCountTrend(List<Orders> orders, int days) {
        List<Map<String, Object>> list = new ArrayList<>();
        for (LocalDate date : recentDates(days)) {
            long count = orders.stream()
                    .filter(item -> item.getCreateTime() != null && item.getCreateTime().toLocalDate().isEqual(date))
                    .count();
            list.add(chartPoint(date.toString(), count));
        }
        return list;
    }

    private List<Map<String, Object>> buildDailyRevenueTrend(List<Orders> orders, int days) {
        List<Map<String, Object>> list = new ArrayList<>();
        for (LocalDate date : recentDates(days)) {
            BigDecimal amount = orders.stream()
                    .filter(item -> item.getPayTime() != null && item.getPayTime().toLocalDate().isEqual(date))
                    .map(Orders::getPayAmount)
                    .filter(value -> value != null)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            list.add(chartPoint(date.toString(), amount));
        }
        return list;
    }

    private List<Map<String, Object>> buildServiceSalesRank(List<ServiceItem> services, int limit) {
        return services.stream()
                .sorted(Comparator.comparing(ServiceItem::getSales, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .limit(limit)
                .map(item -> {
                    Map<String, Object> map = new LinkedHashMap<>();
                    map.put("name", item.getName());
                    map.put("value", item.getSales() == null ? 0 : item.getSales());
                    return map;
                })
                .toList();
    }

    private List<Map<String, Object>> buildOrderStatusPercent(List<Orders> orders) {
        Map<String, Long> grouped = orders.stream()
                .collect(Collectors.groupingBy(Orders::getOrderStatus, LinkedHashMap::new, Collectors.counting()));
        return grouped.entrySet().stream()
                .map(entry -> piePoint(orderStatusLabel(entry.getKey()), entry.getValue()))
                .toList();
    }

    private String orderStatusLabel(String status) {
        return switch (status) {
            case "pending_payment" -> "待付款";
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

    private List<Map<String, Object>> buildCategoryRevenuePercent(List<Orders> orders) {
        Map<String, BigDecimal> grouped = new LinkedHashMap<>();
        for (Orders order : orders) {
            String category = StringUtils.defaultIfBlank(order.getServiceCategory(), "其他");
            grouped.merge(category, defaultDecimal(order.getPayAmount()), BigDecimal::add);
        }
        return grouped.entrySet().stream()
                .map(entry -> piePoint(entry.getKey(), entry.getValue()))
                .toList();
    }

    private List<LocalDate> recentDates(int days) {
        List<LocalDate> dates = new ArrayList<>();
        for (int i = days - 1; i >= 0; i--) {
            dates.add(LocalDate.now().minusDays(i));
        }
        return dates;
    }

    private Map<String, Object> chartPoint(String date, Object value) {
        Map<String, Object> point = new LinkedHashMap<>();
        point.put("date", date);
        point.put("value", value);
        return point;
    }

    private Map<String, Object> piePoint(String name, Object value) {
        Map<String, Object> point = new LinkedHashMap<>();
        point.put("name", name);
        point.put("value", value);
        return point;
    }
}
