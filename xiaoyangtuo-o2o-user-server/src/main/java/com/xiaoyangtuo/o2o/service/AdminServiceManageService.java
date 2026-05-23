package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.ServiceAuditDTO;
import com.xiaoyangtuo.o2o.dto.ServiceQueryDTO;
import com.xiaoyangtuo.o2o.vo.AdminServiceVO;

public interface AdminServiceManageService {

    PageResult<AdminServiceVO> list(ServiceQueryDTO dto);

    AdminServiceVO detail(Long id);

    void offline(Long id, ServiceAuditDTO dto);
}
