package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ShopStatusDTO;
import com.xiaoyangtuo.o2o.dto.ShopUpdateDTO;
import com.xiaoyangtuo.o2o.service.MerchantShopService;
import com.xiaoyangtuo.o2o.vo.MerchantShopVO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/api/merchant/shop")
public class MerchantShopController {

    private final MerchantShopService merchantShopService;

    public MerchantShopController(MerchantShopService merchantShopService) {
        this.merchantShopService = merchantShopService;
    }

    @GetMapping
    public Result<MerchantShopVO> detail() {
        return Result.success(merchantShopService.getShop());
    }

    @PutMapping
    public Result<MerchantShopVO> update(@RequestBody ShopUpdateDTO dto) {
        return Result.success(merchantShopService.updateShop(dto));
    }

    @PutMapping("/status")
    public Result<MerchantShopVO> updateStatus(@Valid @RequestBody ShopStatusDTO dto) {
        return Result.success(merchantShopService.updateStatus(dto));
    }
}
