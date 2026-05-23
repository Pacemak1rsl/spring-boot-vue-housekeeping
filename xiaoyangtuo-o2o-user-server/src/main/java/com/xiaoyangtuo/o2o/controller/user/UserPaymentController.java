package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.PayOrderDTO;
import com.xiaoyangtuo.o2o.service.UserPaymentService;
import com.xiaoyangtuo.o2o.vo.OrderDetailVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user/pay")
public class UserPaymentController {

    private final UserPaymentService userPaymentService;

    public UserPaymentController(UserPaymentService userPaymentService) {
        this.userPaymentService = userPaymentService;
    }

    @PostMapping("/orders/{id}")
    public Result<OrderDetailVO> pay(@PathVariable Long id, @Valid @RequestBody PayOrderDTO dto) {
        return Result.success(userPaymentService.pay(id, dto));
    }

    @PostMapping("/wechat/create")
    public Result<Map<String, Object>> createWechat(@RequestParam("orderId") Long orderId) {
        return Result.success(userPaymentService.createWechatPayOrder(orderId));
    }

    @GetMapping("/wechat/status/{orderId}")
    public Result<Map<String, Object>> status(@PathVariable Long orderId) {
        return Result.success(userPaymentService.queryWechatPayStatus(orderId));
    }
}
