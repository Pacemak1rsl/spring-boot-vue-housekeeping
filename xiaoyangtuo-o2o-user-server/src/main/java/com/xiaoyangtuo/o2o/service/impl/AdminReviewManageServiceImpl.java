package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.ReviewQueryDTO;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminReviewManageService;
import com.xiaoyangtuo.o2o.vo.AdminReviewVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminReviewManageServiceImpl implements AdminReviewManageService {

    private final ReviewMapper reviewMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminReviewManageServiceImpl(ReviewMapper reviewMapper,
                                        AdminDataSupport adminDataSupport,
                                        AdminLogService adminLogService) {
        this.reviewMapper = reviewMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminReviewVO> list(ReviewQueryDTO dto) {
        List<AdminReviewVO> records = reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                        .orderByDesc(Review::getCreateTime))
                .stream()
                .filter(item -> StringUtils.isBlank(dto.getKeyword())
                        || StringUtils.contains(item.getServiceName(), dto.getKeyword())
                        || StringUtils.contains(item.getUserName(), dto.getKeyword())
                        || StringUtils.contains(item.getOrderNo(), dto.getKeyword()))
                .filter(item -> dto.getMerchantId() == null || dto.getMerchantId().equals(item.getMerchantId()))
                .filter(item -> dto.getServiceId() == null || dto.getServiceId().equals(item.getServiceId()))
                .filter(item -> dto.getScore() == null || dto.getScore().equals(item.getScore()))
                .filter(item -> StringUtils.isBlank(dto.getStatus()) || StringUtils.equals(adminDataSupport.reviewViewStatus(item.getStatus()), dto.getStatus()))
                .filter(item -> StringUtils.isBlank(dto.getReplyStatus())
                        || ("replied".equals(dto.getReplyStatus()) && StringUtils.isNotBlank(item.getReply()))
                        || ("unreplied".equals(dto.getReplyStatus()) && StringUtils.isBlank(item.getReply())))
                .map(adminDataSupport::toReviewVO)
                .toList();
        return adminDataSupport.paginate(records, dto.getPage(), dto.getSize());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void hide(Long id) {
        Review review = adminDataSupport.requireReview(id);
        review.setStatus(Constants.REVIEW_STATUS_HIDDEN);
        reviewMapper.updateById(review);
        adminLogService.record("评价管理", "隐藏", "隐藏评价: " + review.getOrderNo(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void restore(Long id) {
        Review review = adminDataSupport.requireReview(id);
        review.setStatus(Constants.REVIEW_STATUS_NORMAL);
        reviewMapper.updateById(review);
        adminLogService.record("评价管理", "恢复", "恢复评价: " + review.getOrderNo(), Constants.LOG_RESULT_SUCCESS);
    }
}
