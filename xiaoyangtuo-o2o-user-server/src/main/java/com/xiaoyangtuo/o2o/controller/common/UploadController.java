package com.xiaoyangtuo.o2o.controller.common;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.UploadService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api/common/upload")
public class UploadController {

    private final UploadService uploadService;

    public UploadController(UploadService uploadService) {
        this.uploadService = uploadService;
    }

    @PostMapping
    public Result<Map<String, String>> upload(@RequestPart("file") MultipartFile file) {
        return Result.success(uploadService.upload(file));
    }
}
