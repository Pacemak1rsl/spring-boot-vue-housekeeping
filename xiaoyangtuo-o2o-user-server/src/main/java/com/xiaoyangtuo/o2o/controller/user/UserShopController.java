package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.UserShopQueryService;
import com.xiaoyangtuo.o2o.vo.ReviewVO;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;
import com.xiaoyangtuo.o2o.vo.ShopDetailVO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user/shops")
public class UserShopController {

    private final UserShopQueryService userShopQueryService;

    public UserShopController(UserShopQueryService userShopQueryService) {
        this.userShopQueryService = userShopQueryService;
    }

    @GetMapping("/{id}")
    public Result<ShopDetailVO> detail(@PathVariable Long id) {
        return Result.success(userShopQueryService.getShopDetail(id));
    }

    @GetMapping("/{id}/services")
    public Result<List<ServiceListVO>> services(@PathVariable Long id) {
        return Result.success(userShopQueryService.getShopServices(id));
    }

    @GetMapping("/{id}/reviews")
    public Result<List<ReviewVO>> reviews(@PathVariable Long id) {
        return Result.success(userShopQueryService.getShopReviews(id));
    }
}
