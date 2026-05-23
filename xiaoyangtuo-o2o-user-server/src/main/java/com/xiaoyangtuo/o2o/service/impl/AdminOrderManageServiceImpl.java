package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.OrderQueryDTO;
import com.xiaoyangtuo.o2o.dto.RefundHandleDTO;
import com.xiaoyangtuo.o2o.entity.FinanceRecord;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.RefundRecord;
import com.xiaoyangtuo.o2o.mapper.FinanceRecordMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.RefundRecordMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminOrderManageService;
import com.xiaoyangtuo.o2o.vo.AdminOrderDetailVO;
import com.xiaoyangtuo.o2o.vo.AdminOrderVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
public class AdminOrderManageServiceImpl implements AdminOrderManageService {

    private final OrdersMapper ordersMapper;
    private final MerchantMapper merchantMapper;
    private final FinanceRecordMapper financeRecordMapper;
    private final RefundRecordMapper refundRecordMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminOrderManageServiceImpl(OrdersMapper ordersMapper,
                                        MerchantMapper merchantMapper,
                                        FinanceRecordMapper financeRecordMapper,
                                        RefundRecordMapper refundRecordMapper,
                                        AdminDataSupport adminDataSupport,
                                        AdminLogService adminLogService) {
        this.ordersMapper = ordersMapper;
        this.merchantMapper = merchantMapper;
        this.financeRecordMapper = financeRecordMapper;
        this.refundRecordMapper = refundRecordMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminOrderVO> list(OrderQueryDTO dto) {
        List<AdminOrderVO> records = ordersMapper.selectList(new LambdaQueryWrapper<Orders>()
                        .orderByDesc(Orders::getCreateTime))
                .stream()
                .filter(order -> StringUtils.isBlank(dto.getOrderNo()) || StringUtils.contains(order.getOrderNo(), dto.getOrderNo()))
                .filter(order -> StringUtils.isBlank(dto.getUserKeyword()) || StringUtils.contains(order.getUserName(), dto.getUserKeyword())
                        || StringUtils.contains(order.getUserPhone(), dto.getUserKeyword()))
                .filter(order -> dto.getMerchantId() == null || order.getMerchantId().equals(dto.getMerchantId()))
                .filter(order -> {
                    if (StringUtils.isBlank(dto.getMerchantKeyword())) return true;
                    Merchant merchant = merchantMapper.selectById(order.getMerchantId());
                    return merchant != null && StringUtils.contains(merchant.getMerchantName(), dto.getMerchantKeyword());
                })
                .filter(order -> StringUtils.isBlank(dto.getCategoryType()) || StringUtils.equals(order.getServiceCategory(), dto.getCategoryType()))
                .filter(order -> StringUtils.isBlank(dto.getOrderStatus()) || StringUtils.equals(order.getOrderStatus(), dto.getOrderStatus()))
                .filter(order -> StringUtils.isBlank(dto.getPayStatus()) || StringUtils.equals(order.getPayStatus(), dto.getPayStatus()))
                .filter(order -> adminDataSupport.inDateRange(order.getCreateTime(), dto.getStartDate(), dto.getEndDate()))
                .map(adminDataSupport::toOrderVO)
                .toList();
        return adminDataSupport.paginate(records, dto.getPage(), dto.getSize());
    }

    @Override
    public AdminOrderDetailVO detail(Long id) {
        return adminDataSupport.toOrderDetailVO(adminDataSupport.requireOrder(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void markAbnormal(Long id, String remark) {
        Orders order = adminDataSupport.requireOrder(id);
        order.setAbnormal(1);
        order.setAbnormalRemark(StringUtils.defaultIfBlank(remark, "管理员标记异常"));
        ordersMapper.updateById(order);
        adminLogService.record("订单管理", "标记异常", "标记订单异常: " + order.getOrderNo(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void refund(Long id, RefundHandleDTO dto) {
        Orders order = adminDataSupport.requireOrder(id);
        if (!Constants.PAY_PAID.equals(order.getPayStatus()) && !Constants.ORDER_REFUNDING.equals(order.getOrderStatus())) {
            throw new BusinessException("当前订单状态不支持退款");
        }
        if (dto.getRefundAmount() != null && dto.getRefundAmount().compareTo(order.getPayAmount()) > 0) {
            throw new BusinessException("退款金额不能大于订单实付金额");
        }
        BigDecimal refundAmount = dto.getRefundAmount() != null ? dto.getRefundAmount() : order.getPayAmount();

        RefundRecord refundRecord = new RefundRecord();
        refundRecord.setOrderId(order.getId());
        refundRecord.setOrderNo(order.getOrderNo());
        refundRecord.setUserId(order.getUserId());
        refundRecord.setMerchantId(order.getMerchantId());
        refundRecord.setRefundAmount(refundAmount);
        refundRecord.setRefundReason(dto.getRefundReason());
        refundRecord.setRefundStatus(Constants.REFUND_STATUS_REFUNDED);
        refundRecord.setHandleRemark(dto.getHandleRemark());
        refundRecordMapper.insert(refundRecord);

        order.setPayStatus(Constants.PAY_REFUNDED);
        order.setOrderStatus(Constants.ORDER_REFUNDED);
        ordersMapper.updateById(order);

        FinanceRecord financeRecord = new FinanceRecord();
        financeRecord.setOrderNo(order.getOrderNo());
        financeRecord.setUserId(order.getUserId());
        financeRecord.setMerchantId(order.getMerchantId());
        financeRecord.setServiceName(order.getServiceName());
        financeRecord.setPayAmount(refundAmount.negate());
        financeRecord.setActualAmount(refundAmount.negate());
        financeRecord.setPayType(order.getPayType());
        financeRecord.setFinanceType(Constants.FINANCE_TYPE_REFUND);
        financeRecord.setStatus(Constants.FINANCE_STATUS_NORMAL);
        financeRecord.setCreateTime(LocalDateTime.now());
        financeRecordMapper.insert(financeRecord);

        adminLogService.record("订单管理", "退款处理", "退款订单: " + order.getOrderNo() + ", 金额: " + refundAmount, Constants.LOG_RESULT_SUCCESS);
    }
}
