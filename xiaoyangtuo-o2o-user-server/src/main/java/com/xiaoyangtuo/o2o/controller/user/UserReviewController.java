package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ReviewCreateDTO;
import com.xiaoyangtuo.o2o.service.UserReviewService;
import com.xiaoyangtuo.o2o.vo.ReviewVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserReviewController {

    private final UserReviewService userReviewService;

    public UserReviewController(UserReviewService userReviewService) {
        this.userReviewService = userReviewService;
    }

    @PostMapping("/reviews")
    public Result<Void> create(@Valid @RequestBody ReviewCreateDTO dto) {
        userReviewService.create(dto);
        return Result.success();
    }

    @GetMapping("/reviews")
    public Result<List<ReviewVO>> myReviews() {
        return Result.success(userReviewService.myReviews());
    }
}
