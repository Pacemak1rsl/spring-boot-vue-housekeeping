package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.MerchantServiceCreateDTO;
import com.xiaoyangtuo.o2o.dto.MerchantServiceUpdateDTO;
import com.xiaoyangtuo.o2o.service.MerchantServiceManageService;
import com.xiaoyangtuo.o2o.vo.MerchantServiceDetailVO;
import com.xiaoyangtuo.o2o.vo.MerchantServiceListVO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Validated
@RestController
@RequestMapping("/api/merchant/services")
public class MerchantServiceController {

    private final MerchantServiceManageService merchantServiceManageService;

    public MerchantServiceController(MerchantServiceManageService merchantServiceManageService) {
        this.merchantServiceManageService = merchantServiceManageService;
    }

    @GetMapping
    public Result<List<MerchantServiceListVO>> list(@RequestParam(required = false) String keyword,
                                                    @RequestParam(required = false) Long categoryId,
                                                    @RequestParam(required = false) String categoryType,
                                                    @RequestParam(required = false) String reviewStatus,
                                                    @RequestParam(required = false) String saleStatus,
                                                    @RequestParam(required = false) String status,
                                                    @RequestParam(defaultValue = "1") long page,
                                                    @RequestParam(defaultValue = "20") long size) {
        return Result.success(merchantServiceManageService.list(keyword, categoryId, categoryType, reviewStatus, saleStatus, status, page, size));
    }

    @GetMapping("/options")
    public Result<Map<String, Object>> options() {
        return Result.success(merchantServiceManageService.options());
    }

    @GetMapping("/{id}")
    public Result<MerchantServiceDetailVO> detail(@PathVariable Long id) {
        return Result.success(merchantServiceManageService.detail(id));
    }

    @PostMapping
    public Result<MerchantServiceDetailVO> create(@Valid @RequestBody MerchantServiceCreateDTO dto) {
        return Result.success(merchantServiceManageService.create(dto));
    }

    @PostMapping("/draft")
    public Result<MerchantServiceDetailVO> saveDraft(@Valid @RequestBody MerchantServiceCreateDTO dto) {
        return Result.success(merchantServiceManageService.saveDraft(dto));
    }

    @PutMapping("/{id}")
    public Result<MerchantServiceDetailVO> update(@PathVariable Long id, @Valid @RequestBody MerchantServiceUpdateDTO dto) {
        return Result.success(merchantServiceManageService.update(id, dto));
    }

    @PutMapping("/{id}/submit-review")
    public Result<MerchantServiceDetailVO> submitReview(@PathVariable Long id) {
        return Result.success(merchantServiceManageService.submitReview(id));
    }

    @PutMapping("/{id}/online")
    public Result<MerchantServiceDetailVO> online(@PathVariable Long id) {
        return Result.success(merchantServiceManageService.online(id));
    }

    @PutMapping("/{id}/offline")
    public Result<MerchantServiceDetailVO> offline(@PathVariable Long id) {
        return Result.success(merchantServiceManageService.offline(id));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        merchantServiceManageService.delete(id);
        return Result.success();
    }
}
