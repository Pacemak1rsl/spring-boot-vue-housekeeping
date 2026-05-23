package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.MerchantApplyDTO;
import com.xiaoyangtuo.o2o.service.MerchantApplyService;
import com.xiaoyangtuo.o2o.vo.MerchantApplyVO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/merchant/apply")
public class MerchantApplyController {

    private final MerchantApplyService merchantApplyService;

    public MerchantApplyController(MerchantApplyService merchantApplyService) {
        this.merchantApplyService = merchantApplyService;
    }

    @PostMapping
    public Result<MerchantApplyVO> submit(@Valid @RequestBody MerchantApplyDTO dto) {
        return Result.success(merchantApplyService.submit(dto));
    }

    @GetMapping("/status")
    public Result<MerchantApplyVO> status(@RequestParam String account) {
        return Result.success(merchantApplyService.getStatus(account));
    }
}
