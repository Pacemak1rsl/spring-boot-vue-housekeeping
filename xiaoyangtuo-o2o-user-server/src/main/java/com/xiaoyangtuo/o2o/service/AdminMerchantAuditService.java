package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.MerchantAuditDTO;
import com.xiaoyangtuo.o2o.vo.AdminMerchantApplyVO;

public interface AdminMerchantAuditService {

    PageResult<AdminMerchantApplyVO> list(String keyword, String status, long page, long size);

    AdminMerchantApplyVO detail(Long id);

    void approve(Long id);

    void reject(Long id, MerchantAuditDTO dto);
}
