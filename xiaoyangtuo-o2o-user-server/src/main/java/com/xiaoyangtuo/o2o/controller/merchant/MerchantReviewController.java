package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ReviewReplyDTO;
import com.xiaoyangtuo.o2o.service.MerchantReviewService;
import com.xiaoyangtuo.o2o.vo.MerchantReviewVO;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/merchant/reviews")
public class MerchantReviewController {

    private final MerchantReviewService merchantReviewService;

    public MerchantReviewController(MerchantReviewService merchantReviewService) {
        this.merchantReviewService = merchantReviewService;
    }

    @GetMapping
    public Result<List<MerchantReviewVO>> list(@RequestParam(required = false) Long serviceId,
                                               @RequestParam(required = false) String serviceName,
                                               @RequestParam(required = false) Integer score,
                                               @RequestParam(required = false) Boolean replied,
                                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                               @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                                               @RequestParam(defaultValue = "1") long page,
                                               @RequestParam(defaultValue = "20") long size) {
        return Result.success(merchantReviewService.list(serviceId, serviceName, score, replied, startDate, endDate, page, size));
    }

    @PutMapping("/{id}/reply")
    public Result<MerchantReviewVO> reply(@PathVariable Long id, @Valid @RequestBody ReviewReplyDTO dto) {
        return Result.success(merchantReviewService.reply(id, dto));
    }
}
