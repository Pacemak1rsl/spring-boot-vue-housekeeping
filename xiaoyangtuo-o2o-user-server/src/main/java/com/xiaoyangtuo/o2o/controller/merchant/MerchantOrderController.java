package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.MerchantOrderCancelDTO;
import com.xiaoyangtuo.o2o.service.MerchantOrderService;
import com.xiaoyangtuo.o2o.vo.MerchantOrderDetailVO;
import com.xiaoyangtuo.o2o.vo.MerchantOrderListVO;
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
@RequestMapping("/api/merchant/orders")
public class MerchantOrderController {

    private final MerchantOrderService merchantOrderService;

    public MerchantOrderController(MerchantOrderService merchantOrderService) {
        this.merchantOrderService = merchantOrderService;
    }

    @GetMapping
    public Result<List<MerchantOrderListVO>> list(@RequestParam(required = false) String orderNo,
                                                  @RequestParam(required = false) String serviceName,
                                                  @RequestParam(required = false) String status,
                                                  @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
                                                  @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
                                                  @RequestParam(defaultValue = "1") long page,
                                                  @RequestParam(defaultValue = "20") long size) {
        return Result.success(merchantOrderService.list(orderNo, serviceName, status, startDate, endDate, page, size));
    }

    @GetMapping("/{id}")
    public Result<MerchantOrderDetailVO> detail(@PathVariable Long id) {
        return Result.success(merchantOrderService.detail(id));
    }

    @PutMapping("/{id}/accept")
    public Result<MerchantOrderDetailVO> accept(@PathVariable Long id) {
        return Result.success(merchantOrderService.accept(id));
    }

    @PutMapping("/{id}/finish")
    public Result<MerchantOrderDetailVO> finish(@PathVariable Long id) {
        return Result.success(merchantOrderService.finish(id));
    }

    @PutMapping("/{id}/cancel")
    public Result<MerchantOrderDetailVO> cancel(@PathVariable Long id,
                                                @RequestBody(required = false) MerchantOrderCancelDTO dto) {
        return Result.success(merchantOrderService.cancel(id, dto == null ? new MerchantOrderCancelDTO() : dto));
    }
}
