package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.OrderCreateDTO;
import com.xiaoyangtuo.o2o.service.UserOrderService;
import com.xiaoyangtuo.o2o.vo.OrderDetailVO;
import com.xiaoyangtuo.o2o.vo.OrderListVO;
import com.xiaoyangtuo.o2o.vo.OrderTrackVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user/orders")
public class UserOrderController {

    private final UserOrderService userOrderService;

    public UserOrderController(UserOrderService userOrderService) {
        this.userOrderService = userOrderService;
    }

    @PostMapping
    public Result<Map<String, Object>> create(@Valid @RequestBody OrderCreateDTO dto) {
        return Result.success(userOrderService.create(dto));
    }

    @GetMapping
    public Result<PageResult<OrderListVO>> list(@RequestParam(defaultValue = "all") String status,
                                                @RequestParam(defaultValue = "1") long page,
                                                @RequestParam(defaultValue = "10") long size) {
        return Result.success(userOrderService.list(status, page, size));
    }

    @GetMapping("/{id}")
    public Result<OrderDetailVO> detail(@PathVariable Long id) {
        return Result.success(userOrderService.detail(id));
    }

    @GetMapping("/{id}/track")
    public Result<OrderTrackVO> track(@PathVariable Long id) {
        return Result.success(userOrderService.track(id));
    }

    @PutMapping("/{id}/cancel")
    public Result<OrderDetailVO> cancel(@PathVariable Long id) {
        return Result.success(userOrderService.cancel(id));
    }

    @PutMapping("/{id}/refund")
    public Result<OrderDetailVO> refund(@PathVariable Long id) {
        return Result.success(userOrderService.refund(id));
    }

    @PutMapping("/{id}/demo-accept")
    public Result<OrderDetailVO> demoAccept(@PathVariable Long id) {
        return Result.success(userOrderService.demoAccept(id));
    }

    @PutMapping("/{id}/demo-finish")
    public Result<OrderDetailVO> demoFinish(@PathVariable Long id) {
        return Result.success(userOrderService.demoFinish(id));
    }
}
