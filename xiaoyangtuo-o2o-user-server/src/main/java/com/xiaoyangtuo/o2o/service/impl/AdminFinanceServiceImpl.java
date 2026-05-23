package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.entity.FinanceRecord;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.mapper.FinanceRecordMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.service.AdminFinanceService;
import com.xiaoyangtuo.o2o.vo.AdminFinanceRecordVO;
import com.xiaoyangtuo.o2o.vo.AdminFinanceSummaryVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminFinanceServiceImpl implements AdminFinanceService {

    private final FinanceRecordMapper financeRecordMapper;
    private final MerchantMapper merchantMapper;
    private final OrdersMapper ordersMapper;
    private final AdminDataSupport adminDataSupport;

    public AdminFinanceServiceImpl(FinanceRecordMapper financeRecordMapper,
                                    MerchantMapper merchantMapper,
                                    OrdersMapper ordersMapper,
                                    AdminDataSupport adminDataSupport) {
        this.financeRecordMapper = financeRecordMapper;
        this.merchantMapper = merchantMapper;
        this.ordersMapper = ordersMapper;
        this.adminDataSupport = adminDataSupport;
    }

    @Override
    public AdminFinanceSummaryVO summary() {
        List<FinanceRecord> allFinance = financeRecordMapper.selectList(new LambdaQueryWrapper<FinanceRecord>());

        BigDecimal totalAmount = allFinance.stream()
                .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                .map(f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        LocalDate today = LocalDate.now();
        BigDecimal todayAmount = allFinance.stream()
                .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                .filter(f -> f.getCreateTime() != null && f.getCreateTime().toLocalDate().equals(today))
                .map(f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        LocalDate monthStart = today.withDayOfMonth(1);
        BigDecimal monthAmount = allFinance.stream()
                .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                .filter(f -> f.getCreateTime() != null && !f.getCreateTime().toLocalDate().isBefore(monthStart))
                .map(f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal refundAmount = allFinance.stream()
                .filter(f -> Constants.FINANCE_TYPE_REFUND.equals(f.getFinanceType()))
                .map(f -> f.getActualAmount() != null ? f.getActualAmount().abs() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal platformFee = allFinance.stream()
                .map(f -> f.getPlatformFee() != null ? f.getPlatformFee() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal merchantAmount = allFinance.stream()
                .filter(f -> Constants.FINANCE_TYPE_SETTLEMENT.equals(f.getFinanceType()))
                .map(f -> f.getMerchantAmount() != null ? f.getMerchantAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal orderAmount = allFinance.stream()
                .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                .map(f -> f.getPayAmount() != null ? f.getPayAmount() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal actualAmount = totalAmount.subtract(refundAmount);

        AdminFinanceSummaryVO vo = new AdminFinanceSummaryVO();
        vo.setTotalAmount(totalAmount);
        vo.setTodayAmount(todayAmount);
        vo.setMonthAmount(monthAmount);
        vo.setOrderAmount(orderAmount);
        vo.setRefundAmount(refundAmount);
        vo.setActualAmount(actualAmount);
        vo.setPlatformFee(platformFee);
        vo.setMerchantAmount(merchantAmount);
        return vo;
    }

    @Override
    public PageResult<AdminFinanceRecordVO> records(String orderNo,
                                                     Long merchantId,
                                                     String payType,
                                                     String financeType,
                                                     LocalDate startDate,
                                                     LocalDate endDate,
                                                     long page,
                                                     long size) {
        List<AdminFinanceRecordVO> records = financeRecordMapper.selectList(new LambdaQueryWrapper<FinanceRecord>()
                        .orderByDesc(FinanceRecord::getCreateTime))
                .stream()
                .filter(f -> StringUtils.isBlank(orderNo) || StringUtils.contains(f.getOrderNo(), orderNo))
                .filter(f -> merchantId == null || f.getMerchantId().equals(merchantId))
                .filter(f -> StringUtils.isBlank(payType) || StringUtils.equals(f.getPayType(), payType))
                .filter(f -> StringUtils.isBlank(financeType) || StringUtils.equals(f.getFinanceType(), financeType))
                .filter(f -> adminDataSupport.inDateRange(f.getCreateTime(), startDate, endDate))
                .map(adminDataSupport::toFinanceRecordVO)
                .toList();
        return adminDataSupport.paginate(records, page, size);
    }

    @Override
    public Map<String, List<Map<String, Object>>> charts() {
        Map<String, List<Map<String, Object>>> result = new LinkedHashMap<>();

        List<FinanceRecord> allFinance = financeRecordMapper.selectList(new LambdaQueryWrapper<FinanceRecord>());
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM-dd");

        // revenueTrend: 近7日交易额
        result.put("revenueTrend", buildRevenueTrend(allFinance, fmt));

        // payTypePercent: 支付方式占比
        result.put("payTypePercent", buildPayTypePercent(allFinance));

        // merchantRevenueRank: 商家营收排行
        result.put("merchantRevenueRank", buildMerchantRank(allFinance));

        // refundTrend: 退款趋势
        result.put("refundTrend", buildRefundTrend(allFinance, fmt));

        return result;
    }

    private List<Map<String, Object>> buildRevenueTrend(List<FinanceRecord> records, DateTimeFormatter fmt) {
        List<Map<String, Object>> trend = new ArrayList<>();
        for (int i = 6; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            BigDecimal dayAmount = records.stream()
                    .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                    .filter(f -> f.getCreateTime() != null && f.getCreateTime().toLocalDate().equals(date))
                    .map(f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("date", date.format(fmt));
            item.put("value", dayAmount);
            trend.add(item);
        }
        return trend;
    }

    private List<Map<String, Object>> buildPayTypePercent(List<FinanceRecord> records) {
        Map<String, BigDecimal> grouped = records.stream()
                .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                .collect(Collectors.groupingBy(
                        f -> StringUtils.defaultIfBlank(f.getPayType(), "未知"),
                        Collectors.reducing(BigDecimal.ZERO, f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO, BigDecimal::add)));
        BigDecimal total = grouped.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        return grouped.entrySet().stream().map(e -> {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("type", e.getKey());
            item.put("amount", e.getValue());
            item.put("percent", total.compareTo(BigDecimal.ZERO) > 0
                    ? e.getValue().divide(total, 4, RoundingMode.HALF_UP).multiply(BigDecimal.valueOf(100))
                    : BigDecimal.ZERO);
            return item;
        }).toList();
    }

    private List<Map<String, Object>> buildMerchantRank(List<FinanceRecord> records) {
        return records.stream()
                .filter(f -> Constants.FINANCE_TYPE_PAYMENT.equals(f.getFinanceType()))
                .collect(Collectors.groupingBy(
                        FinanceRecord::getMerchantId,
                        Collectors.reducing(BigDecimal.ZERO, f -> f.getActualAmount() != null ? f.getActualAmount() : BigDecimal.ZERO, BigDecimal::add)))
                .entrySet().stream()
                .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                .limit(10)
                .map(e -> {
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("merchantId", e.getKey());
                    Merchant m = merchantMapper.selectById(e.getKey());
                    item.put("merchantName", m != null ? m.getMerchantName() : "未知");
                    item.put("amount", e.getValue());
                    return item;
                }).toList();
    }

    private List<Map<String, Object>> buildRefundTrend(List<FinanceRecord> records, DateTimeFormatter fmt) {
        List<Map<String, Object>> trend = new ArrayList<>();
        for (int i = 6; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            BigDecimal dayAmount = records.stream()
                    .filter(f -> Constants.FINANCE_TYPE_REFUND.equals(f.getFinanceType()))
                    .filter(f -> f.getCreateTime() != null && f.getCreateTime().toLocalDate().equals(date))
                    .map(f -> f.getActualAmount() != null ? f.getActualAmount().abs() : BigDecimal.ZERO)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("date", date.format(fmt));
            item.put("value", dayAmount);
            trend.add(item);
        }
        return trend;
    }
}
