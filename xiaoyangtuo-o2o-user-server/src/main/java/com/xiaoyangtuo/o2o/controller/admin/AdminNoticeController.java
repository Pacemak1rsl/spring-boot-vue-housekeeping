package com.xiaoyangtuo.o2o.controller.admin;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.NoticeDTO;
import com.xiaoyangtuo.o2o.service.AdminNoticeService;
import com.xiaoyangtuo.o2o.vo.AdminNoticeVO;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/notices")
public class AdminNoticeController {

    private final AdminNoticeService adminNoticeService;

    public AdminNoticeController(AdminNoticeService adminNoticeService) {
        this.adminNoticeService = adminNoticeService;
    }

    @GetMapping
    public Result<PageResult<AdminNoticeVO>> list(@RequestParam(required = false) String keyword,
                                                   @RequestParam(required = false) String position,
                                                   @RequestParam(required = false) String status,
                                                   @RequestParam(defaultValue = "1") long page,
                                                   @RequestParam(defaultValue = "10") long size) {
        return Result.success(adminNoticeService.list(keyword, position, status, page, size));
    }

    @PostMapping
    public Result<AdminNoticeVO> create(@RequestBody NoticeDTO dto) {
        return Result.success(adminNoticeService.create(dto));
    }

    @PutMapping("/{id}")
    public Result<AdminNoticeVO> update(@PathVariable Long id, @RequestBody NoticeDTO dto) {
        return Result.success(adminNoticeService.update(id, dto));
    }

    @PutMapping("/{id}/enable")
    public Result<Void> enable(@PathVariable Long id) {
        adminNoticeService.enable(id);
        return Result.success();
    }

    @PutMapping("/{id}/disable")
    public Result<Void> disable(@PathVariable Long id) {
        adminNoticeService.disable(id);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        adminNoticeService.delete(id);
        return Result.success();
    }
}
