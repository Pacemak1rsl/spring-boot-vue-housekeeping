package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.UserLoginDTO;
import com.xiaoyangtuo.o2o.dto.UserRegisterDTO;
import com.xiaoyangtuo.o2o.vo.LoginVO;
import com.xiaoyangtuo.o2o.vo.UserProfileVO;

import java.util.Map;

public interface UserAuthService {

    void register(UserRegisterDTO dto);

    LoginVO login(UserLoginDTO dto);

    void logout();

    Map<String, Object> getSession();

    UserProfileVO getCurrentProfile();
}
