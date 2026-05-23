package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.UserServiceQueryService;
import com.xiaoyangtuo.o2o.vo.CategoryVO;
import com.xiaoyangtuo.o2o.vo.ReviewVO;
import com.xiaoyangtuo.o2o.vo.ServiceDetailVO;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserServiceController {

    private final UserServiceQueryService userServiceQueryService;

    public UserServiceController(UserServiceQueryService userServiceQueryService) {
        this.userServiceQueryService = userServiceQueryService;
    }

    @GetMapping("/home")
    public Result<Map<String, Object>> home() {
        return Result.success(userServiceQueryService.getHomeData());
    }

    @GetMapping("/categories")
    public Result<List<CategoryVO>> categories() {
        return Result.success(userServiceQueryService.getCategories());
    }

    @GetMapping("/services")
    public Result<PageResult<ServiceListVO>> services(@RequestParam(required = false) String keyword,
                                                      @RequestParam(required = false) Long categoryId,
                                                      @RequestParam(required = false) BigDecimal minPrice,
                                                      @RequestParam(required = false) BigDecimal maxPrice,
                                                      @RequestParam(required = false) BigDecimal score,
                                                      @RequestParam(required = false) BigDecimal distance,
                                                      @RequestParam(defaultValue = "default") String sort,
                                                      @RequestParam(defaultValue = "1") long page,
                                                      @RequestParam(defaultValue = "10") long size) {
        return Result.success(userServiceQueryService.getServices(keyword, categoryId, minPrice, maxPrice, score, distance, sort, page, size));
    }

    @GetMapping("/services/{id}")
    public Result<ServiceDetailVO> serviceDetail(@PathVariable Long id) {
        return Result.success(userServiceQueryService.getServiceDetail(id));
    }

    @GetMapping("/services/{id}/reviews")
    public Result<List<ReviewVO>> serviceReviews(@PathVariable Long id) {
        return Result.success(userServiceQueryService.getServiceReviews(id));
    }
}
