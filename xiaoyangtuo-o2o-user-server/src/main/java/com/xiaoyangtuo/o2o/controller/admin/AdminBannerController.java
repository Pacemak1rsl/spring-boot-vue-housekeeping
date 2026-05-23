package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.BannerDTO;
import com.xiaoyangtuo.o2o.service.AdminBannerService;
import com.xiaoyangtuo.o2o.vo.AdminBannerVO;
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
@RequestMapping("/api/admin/banners")
public class AdminBannerController {

    private final AdminBannerService adminBannerService;

    public AdminBannerController(AdminBannerService adminBannerService) {
        this.adminBannerService = adminBannerService;
    }

    @GetMapping
    public Result<List<AdminBannerVO>> list(@RequestParam(required = false) String status) {
        return Result.success(adminBannerService.list(status));
    }

    @PostMapping
    public Result<AdminBannerVO> create(@RequestBody BannerDTO dto) {
        return Result.success(adminBannerService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<AdminBannerVO> update(@PathVariable Long id, @RequestBody BannerDTO dto) {
        return Result.success(adminBannerService.update(id, dto));
    }

    @PutMapping("/{id}/enable")
    public Result<Void> enable(@PathVariable Long id) {
        adminBannerService.enable(id);
        return Result.success();
    }

    @PutMapping("/{id}/disable")
    public Result<Void> disable(@PathVariable Long id) {
        adminBannerService.disable(id);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        adminBannerService.delete(id);
        return Result.success();
    }
}
