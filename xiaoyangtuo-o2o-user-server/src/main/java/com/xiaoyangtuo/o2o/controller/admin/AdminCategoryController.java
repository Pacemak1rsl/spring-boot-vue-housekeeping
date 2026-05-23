package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.CategoryDTO;
import com.xiaoyangtuo.o2o.service.AdminCategoryService;
import com.xiaoyangtuo.o2o.vo.AdminCategoryVO;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/categories")
public class AdminCategoryController {

    private final AdminCategoryService adminCategoryService;

    public AdminCategoryController(AdminCategoryService adminCategoryService) {
        this.adminCategoryService = adminCategoryService;
    }

    @GetMapping
    public Result<List<AdminCategoryVO>> list(@RequestParam(required = false) String keyword,
                                               @RequestParam(required = false) String status) {
        return Result.success(adminCategoryService.list(keyword, status));
    }

    @PostMapping
    public Result<AdminCategoryVO> create(@RequestBody CategoryDTO dto) {
        return Result.success(adminCategoryService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<AdminCategoryVO> update(@PathVariable Long id, @RequestBody CategoryDTO dto) {
        return Result.success(adminCategoryService.update(id, dto));
    }

    @PutMapping("/{id}/enable")
    public Result<Void> enable(@PathVariable Long id) {
        adminCategoryService.enable(id);
        return Result.success();
    }

    @PutMapping("/{id}/disable")
    public Result<Void> disable(@PathVariable Long id) {
        adminCategoryService.disable(id);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        adminCategoryService.delete(id);
        return Result.success();
    }
}
