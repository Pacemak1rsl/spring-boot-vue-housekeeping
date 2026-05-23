package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.ChangePasswordDTO;
import com.xiaoyangtuo.o2o.dto.UserProfileUpdateDTO;
import com.xiaoyangtuo.o2o.entity.Orders;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.entity.UserCoupon;
import com.xiaoyangtuo.o2o.mapper.OrdersMapper;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.mapper.UserCouponMapper;
import com.xiaoyangtuo.o2o.mapper.UserMapper;
import com.xiaoyangtuo.o2o.service.UserProfileService;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import com.xiaoyangtuo.o2o.vo.UserProfileVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    private final UserMapper userMapper;
    private final OrdersMapper ordersMapper;
    private final UserCouponMapper userCouponMapper;
    private final ReviewMapper reviewMapper;
    private final UserDataSupport userDataSupport;

    public UserProfileServiceImpl(UserMapper userMapper, OrdersMapper ordersMapper, UserCouponMapper userCouponMapper,
                                  ReviewMapper reviewMapper, UserDataSupport userDataSupport) {
        this.userMapper = userMapper;
        this.ordersMapper = ordersMapper;
        this.userCouponMapper = userCouponMapper;
        this.reviewMapper = reviewMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    public UserProfileVO getProfile() {
        User user = userDataSupport.requireCurrentUser();
        return userDataSupport.toUserProfile(fillStats(user));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserProfileVO updateProfile(UserProfileUpdateDTO dto) {
        User user = userDataSupport.requireCurrentUser();
        user.setUsername(dto.getUsername());
        user.setAvatar(dto.getAvatar());
        user.setGender(dto.getGender());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.updateById(user);
        return userDataSupport.toUserProfile(fillStats(user));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updatePassword(ChangePasswordDTO dto) {
        User user = userDataSupport.requireCurrentUser();
        if (!PasswordUtil.matches(dto.getOldPassword(), user.getPassword())) {
            throw new BusinessException("旧密码不正确");
        }
        user.setPassword(PasswordUtil.encode(dto.getNewPassword()));
        user.setUpdateTime(LocalDateTime.now());
        userMapper.updateById(user);
    }

    @Override
    public Map<String, Object> getDashboard() {
        User user = fillStats(userDataSupport.requireCurrentUser());
        List<Orders> recentOrders = ordersMapper.selectList(new LambdaQueryWrapper<Orders>()
                .eq(Orders::getUserId, user.getId())
                .orderByDesc(Orders::getCreateTime)
                .last("limit 4"));

        Map<String, Object> profile = new LinkedHashMap<>();
        profile.put("id", user.getId());
        profile.put("username", user.getPhone());
        profile.put("nickname", user.getUsername());
        profile.put("phone", user.getPhone());
        profile.put("avatar", user.getAvatar());

        long pendingPayment = countOrders(user.getId(), Constants.ORDER_PENDING_PAYMENT);
        long pendingAccept = countOrders(user.getId(), Constants.ORDER_PENDING_ACCEPT);
        long pendingReview = countOrders(user.getId(), Constants.ORDER_PENDING_REVIEW);
        long couponCount = userCouponMapper.selectCount(new LambdaQueryWrapper<UserCoupon>()
                .eq(UserCoupon::getUserId, user.getId())
                .eq(UserCoupon::getStatus, Constants.COUPON_UNUSED));

        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("pendingPayment", pendingPayment);
        stats.put("pendingAccept", pendingAccept);
        stats.put("pendingReview", pendingReview);
        stats.put("couponCount", couponCount);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("profile", profile);
        result.put("stats", stats);
        result.put("recentOrders", recentOrders.stream().map(userDataSupport::toOrderListVO).toList());
        return result;
    }

    private User fillStats(User user) {
        user.setDeleted(0);
        return user;
    }

    private long countOrders(Long userId, String status) {
        return ordersMapper.selectCount(new LambdaQueryWrapper<Orders>().eq(Orders::getUserId, userId).eq(Orders::getOrderStatus, status));
    }
}
