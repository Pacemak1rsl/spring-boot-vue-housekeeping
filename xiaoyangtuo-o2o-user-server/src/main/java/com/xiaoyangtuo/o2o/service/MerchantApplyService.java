package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.MerchantApplyDTO;
import com.xiaoyangtuo.o2o.vo.MerchantApplyVO;

public interface MerchantApplyService {

    MerchantApplyVO submit(MerchantApplyDTO dto);

    MerchantApplyVO getStatus(String account);
}
