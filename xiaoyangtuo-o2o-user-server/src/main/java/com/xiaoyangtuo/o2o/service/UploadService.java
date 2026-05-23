package com.xiaoyangtuo.o2o.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface UploadService {

    Map<String, String> upload(MultipartFile file);
}
