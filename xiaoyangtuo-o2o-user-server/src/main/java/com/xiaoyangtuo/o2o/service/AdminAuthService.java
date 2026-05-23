package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.AdminLoginDTO;
import com.xiaoyangtuo.o2o.vo.AdminLoginVO;

public interface AdminAuthService {

    AdminLoginVO login(AdminLoginDTO dto);

    void logout();
}
