package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.UserQueryDTO;
import com.xiaoyangtuo.o2o.vo.AdminUserVO;

public interface AdminUserManageService {

    PageResult<AdminUserVO> list(UserQueryDTO dto);

    AdminUserVO detail(Long id);

    void enable(Long id);

    void disable(Long id);
}
