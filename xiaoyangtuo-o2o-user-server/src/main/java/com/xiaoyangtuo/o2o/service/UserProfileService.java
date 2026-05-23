package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.ChangePasswordDTO;
import com.xiaoyangtuo.o2o.dto.UserProfileUpdateDTO;
import com.xiaoyangtuo.o2o.vo.UserProfileVO;

import java.util.Map;

public interface UserProfileService {

    UserProfileVO getProfile();

    UserProfileVO updateProfile(UserProfileUpdateDTO dto);

    void updatePassword(ChangePasswordDTO dto);

    Map<String, Object> getDashboard();
}
