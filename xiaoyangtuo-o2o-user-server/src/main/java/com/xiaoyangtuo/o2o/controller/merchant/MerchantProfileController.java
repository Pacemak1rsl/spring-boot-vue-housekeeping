package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ChangePasswordDTO;
import com.xiaoyangtuo.o2o.dto.MerchantProfileUpdateDTO;
import com.xiaoyangtuo.o2o.service.MerchantProfileService;
import com.xiaoyangtuo.o2o.vo.MerchantProfileVO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/merchant/profile")
public class MerchantProfileController {

    private final MerchantProfileService merchantProfileService;

    public MerchantProfileController(MerchantProfileService merchantProfileService) {
        this.merchantProfileService = merchantProfileService;
    }

    @GetMapping
    public Result<MerchantProfileVO> profile() {
        return Result.success(merchantProfileService.getProfile());
    }

    @PutMapping
    public Result<MerchantProfileVO> update(@RequestBody MerchantProfileUpdateDTO dto) {
        return Result.success(merchantProfileService.updateProfile(dto));
    }

    @PutMapping("/password")
    public Result<Void> changePassword(@Valid @RequestBody ChangePasswordDTO dto) {
        merchantProfileService.changePassword(dto);
        return Result.success();
    }
}
