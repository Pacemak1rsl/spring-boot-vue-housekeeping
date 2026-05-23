package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.MerchantLoginDTO;
import com.xiaoyangtuo.o2o.vo.MerchantLoginVO;

public interface MerchantAuthService {

    MerchantLoginVO login(MerchantLoginDTO dto);

    void logout();
}
