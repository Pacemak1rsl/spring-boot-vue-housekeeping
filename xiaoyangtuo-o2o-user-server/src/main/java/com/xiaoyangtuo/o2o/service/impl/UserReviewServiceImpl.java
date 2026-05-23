package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.dto.ReviewCreateDTO;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.service.UserReviewService;
import com.xiaoyangtuo.o2o.vo.ReviewVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserReviewServiceImpl implements UserReviewService {

    private final ReviewMapper reviewMapper;
    private final OrdersMapper ordersMapper;
    private final UserDataSupport userDataSupport;

    public UserReviewServiceImpl(ReviewMapper reviewMapper, OrdersMapper ordersMapper, UserDataSupport userDataSupport) {
        this.reviewMapper = reviewMapper;
        this.ordersMapper = ordersMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void create(ReviewCreateDTO dto) {
        Long userId = userDataSupport.currentUserId();
        Orders order = ordersMapper.selectById(dto.getOrderId());
        if (order == null || order.getDeleted() == 1 || !userId.equals(order.getUserId())) {
            throw new BusinessException("订单不存在或无权操作");
        }
        if (!"pending_review".equals(order.getOrderStatus())) {
            throw new BusinessException("当前订单不可评价");
        }
        Review exists = reviewMapper.selectOne(new LambdaQueryWrapper<Review>()
                .eq(Review::getOrderId, order.getId())
                .last("limit 1"));
        if (exists != null) {
            throw new BusinessException("该订单已评价");
        }

        Review review = new Review();
        review.setOrderId(order.getId());
        review.setOrderNo(order.getOrderNo());
        review.setUserId(order.getUserId());
        review.setMerchantId(order.getMerchantId());
        review.setShopId(order.getShopId());
        review.setServiceId(order.getServiceId());
        review.setServiceName(order.getServiceName());
        review.setUserName(order.getUserName());
        review.setScore(dto.getScore());
        review.setAttitudeScore(dto.getAttitudeScore());
        review.setQualityScore(dto.getQualityScore());
        review.setPunctualScore(dto.getPunctualScore());
        review.setContent(dto.getContent());
        review.setAnonymous(Boolean.TRUE.equals(dto.getAnonymous()) ? 1 : 0);
        review.setStatus("normal");
        review.setDeleted(0);
        reviewMapper.insert(review);

        order.setOrderStatus("reviewed");
        order.setUpdateTime(LocalDateTime.now());
        ordersMapper.updateById(order);
        userDataSupport.refreshServiceScore(order.getServiceId());
        userDataSupport.refreshShopScore(order.getShopId());
    }

    @Override
    public List<ReviewVO> myReviews() {
        Long userId = userDataSupport.currentUserId();
        return reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                        .eq(Review::getUserId, userId)
                        .orderByDesc(Review::getCreateTime))
                .stream()
                .map(userDataSupport::toReviewVO)
                .toList();
    }

    @Override
    public List<ReviewVO> serviceReviews(Long serviceId) {
        return userDataSupport.serviceReviews(serviceId);
    }

    @Override
    public List<ReviewVO> shopReviews(Long shopId) {
        return userDataSupport.shopReviews(shopId);
    }
}
