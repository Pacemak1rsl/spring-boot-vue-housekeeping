package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ReviewQueryDTO;
import com.xiaoyangtuo.o2o.service.AdminReviewManageService;
import com.xiaoyangtuo.o2o.vo.AdminReviewVO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/reviews")
public class AdminReviewController {

    private final AdminReviewManageService adminReviewManageService;

    public AdminReviewController(AdminReviewManageService adminReviewManageService) {
        this.adminReviewManageService = adminReviewManageService;
    }

    @GetMapping
    public Result<PageResult<AdminReviewVO>> list(ReviewQueryDTO dto) {
        return Result.success(adminReviewManageService.list(dto));
    }

    @PutMapping("/{id}/hide")
    public Result<Void> hide(@PathVariable Long id) {
        adminReviewManageService.hide(id);
        return Result.success();
    }

    @PutMapping("/{id}/restore")
    public Result<Void> restore(@PathVariable Long id) {
        adminReviewManageService.restore(id);
        return Result.success();
    }
}
