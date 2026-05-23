package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.AddressDTO;
import com.xiaoyangtuo.o2o.vo.AddressVO;

import java.util.List;

public interface UserAddressService {

    List<AddressVO> list();

    List<AddressVO> save(AddressDTO dto);

    List<AddressVO> update(Long id, AddressDTO dto);

    List<AddressVO> delete(Long id);

    List<AddressVO> setDefault(Long id);
}
