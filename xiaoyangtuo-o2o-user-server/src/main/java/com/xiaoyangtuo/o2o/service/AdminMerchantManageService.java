package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.MerchantQueryDTO;
import com.xiaoyangtuo.o2o.vo.AdminMerchantVO;

public interface AdminMerchantManageService {

    PageResult<AdminMerchantVO> list(MerchantQueryDTO dto);

    AdminMerchantVO detail(Long id);

    void enable(Long id);

    void disable(Long id);
}
