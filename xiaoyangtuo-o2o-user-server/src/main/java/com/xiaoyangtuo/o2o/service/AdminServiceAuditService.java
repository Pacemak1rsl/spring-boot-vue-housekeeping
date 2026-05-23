package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.ServiceAuditDTO;
import com.xiaoyangtuo.o2o.dto.ServiceQueryDTO;
import com.xiaoyangtuo.o2o.vo.AdminServiceVO;

public interface AdminServiceAuditService {

    PageResult<AdminServiceVO> list(ServiceQueryDTO dto);

    void approve(Long id);

    void reject(Long id, ServiceAuditDTO dto);
}
