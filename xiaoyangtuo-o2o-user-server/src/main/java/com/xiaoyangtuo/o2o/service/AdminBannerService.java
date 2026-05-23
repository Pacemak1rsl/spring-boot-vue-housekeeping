package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.BannerDTO;
import com.xiaoyangtuo.o2o.vo.AdminBannerVO;

import java.util.List;

public interface AdminBannerService {

    List<AdminBannerVO> list(String status);

    AdminBannerVO create(BannerDTO dto);

    AdminBannerVO update(Long id, BannerDTO dto);

    void enable(Long id);

    void disable(Long id);

    void delete(Long id);
}
