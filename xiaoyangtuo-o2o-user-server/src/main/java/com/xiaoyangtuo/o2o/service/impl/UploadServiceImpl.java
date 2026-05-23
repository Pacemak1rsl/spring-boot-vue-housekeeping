package com.xiaoyangtuo.o2o.service.impl;

import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.service.UploadService;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class UploadServiceImpl implements UploadService {

    @Value("${file.upload-path}")
    private String uploadPath;

    @Override
    public Map<String, String> upload(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException("上传文件不能为空");
        }
        try {
            Path basePath = Paths.get(uploadPath).toAbsolutePath().normalize();
            Files.createDirectories(basePath);
            String extension = FilenameUtils.getExtension(file.getOriginalFilename());
            String fileName = UUID.randomUUID().toString().replace("-", "") + (extension == null || extension.isBlank() ? "" : "." + extension);
            Path target = basePath.resolve(fileName);
            file.transferTo(target);
            Map<String, String> result = new LinkedHashMap<>();
            result.put("fileName", fileName);
            result.put("url", "/uploads/" + fileName);
            return result;
        } catch (IOException ex) {
            throw new BusinessException("文件上传失败");
        }
    }
}
