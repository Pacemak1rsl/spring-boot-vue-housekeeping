package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.AdminPasswordUpdateDTO;
import com.xiaoyangtuo.o2o.dto.AdminProfileUpdateDTO;
import com.xiaoyangtuo.o2o.vo.AdminProfileVO;

public interface AdminProfileService {

    AdminProfileVO profile();

    AdminProfileVO update(AdminProfileUpdateDTO dto);

    void updatePassword(AdminPasswordUpdateDTO dto);
}
