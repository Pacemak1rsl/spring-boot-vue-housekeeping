package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.AdminAccountDTO;
import com.xiaoyangtuo.o2o.vo.AdminAccountVO;

import java.util.List;

public interface AdminAccountService {

    List<AdminAccountVO> list();

    AdminAccountVO create(AdminAccountDTO dto);

    AdminAccountVO update(Long id, AdminAccountDTO dto);

    void enable(Long id);

    void disable(Long id);
}
