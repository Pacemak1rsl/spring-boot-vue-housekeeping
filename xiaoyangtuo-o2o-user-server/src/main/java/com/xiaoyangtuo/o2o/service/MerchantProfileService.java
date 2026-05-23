package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.ChangePasswordDTO;
import com.xiaoyangtuo.o2o.dto.MerchantProfileUpdateDTO;
import com.xiaoyangtuo.o2o.vo.MerchantProfileVO;

public interface MerchantProfileService {

    MerchantProfileVO getProfile();

    MerchantProfileVO updateProfile(MerchantProfileUpdateDTO dto);

    void changePassword(ChangePasswordDTO dto);
}
