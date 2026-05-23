package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.UserRecommendService;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/user/recommend")
public class UserRecommendController {

    private final UserRecommendService userRecommendService;

    public UserRecommendController(UserRecommendService userRecommendService) {
        this.userRecommendService = userRecommendService;
    }

    @GetMapping("/services")
    public Result<List<ServiceListVO>> services(@RequestParam(defaultValue = "hot") String type) {
        return Result.success(userRecommendService.recommendServices(type));
    }
}
