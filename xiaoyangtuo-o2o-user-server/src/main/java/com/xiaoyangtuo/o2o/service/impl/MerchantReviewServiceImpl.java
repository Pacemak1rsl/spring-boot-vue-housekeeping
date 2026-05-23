package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.dto.ReviewReplyDTO;
import com.xiaoyangtuo.o2o.entity.Review;
import com.xiaoyangtuo.o2o.mapper.ReviewMapper;
import com.xiaoyangtuo.o2o.service.MerchantReviewService;
import com.xiaoyangtuo.o2o.vo.MerchantReviewVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
public class MerchantReviewServiceImpl implements MerchantReviewService {

    private final ReviewMapper reviewMapper;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantReviewServiceImpl(ReviewMapper reviewMapper, MerchantDataSupport merchantDataSupport) {
        this.reviewMapper = reviewMapper;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    public List<MerchantReviewVO> list(Long serviceId,
                                       String serviceName,
                                       Integer score,
                                       Boolean replied,
                                       LocalDate startDate,
                                       LocalDate endDate,
                                       long page,
                                       long size) {
        List<MerchantReviewVO> result = reviewMapper.selectList(new LambdaQueryWrapper<Review>()
                        .eq(Review::getMerchantId, merchantDataSupport.currentMerchantId()))
                .stream()
                .filter(item -> serviceId == null || serviceId.equals(item.getServiceId()))
                .filter(item -> StringUtils.isBlank(serviceName) || StringUtils.contains(item.getServiceName(), serviceName))
                .filter(item -> score == null || score.equals(item.getScore()))
                .filter(item -> replied == null || (replied ? StringUtils.isNotBlank(item.getReply()) : StringUtils.isBlank(item.getReply())))
                .filter(item -> inDateRange(item.getCreateTime(), startDate, endDate))
                .map(merchantDataSupport::toMerchantReviewVO)
                .sorted(Comparator.comparing(MerchantReviewVO::getCreateTime, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .toList();
        return paginate(result, page, size);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantReviewVO reply(Long id, ReviewReplyDTO dto) {
        Review review = merchantDataSupport.requireReviewOwned(merchantDataSupport.currentMerchantId(), id);
        review.setReply(dto.getReply().trim());
        review.setReplyTime(LocalDateTime.now());
        reviewMapper.updateById(review);
        return merchantDataSupport.toMerchantReviewVO(review);
    }

    private boolean inDateRange(LocalDateTime time, LocalDate startDate, LocalDate endDate) {
        if (time == null) {
            return false;
        }
        LocalDate date = time.toLocalDate();
        if (startDate != null && date.isBefore(startDate)) {
            return false;
        }
        return endDate == null || !date.isAfter(endDate);
    }

    private <T> List<T> paginate(List<T> source, long page, long size) {
        if (source.isEmpty()) {
            return Collections.emptyList();
        }
        long safePage = Math.max(page, 1);
        long safeSize = size <= 0 ? source.size() : size;
        int from = (int) Math.min((safePage - 1) * safeSize, source.size());
        int to = (int) Math.min(from + safeSize, source.size());
        if (from >= to) {
            return Collections.emptyList();
        }
        return source.subList(from, to);
    }
}
