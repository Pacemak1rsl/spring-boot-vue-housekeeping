package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.CategoryDTO;
import com.xiaoyangtuo.o2o.vo.AdminCategoryVO;

import java.util.List;

public interface AdminCategoryService {

    List<AdminCategoryVO> list(String keyword, String status);

    AdminCategoryVO create(CategoryDTO dto);

    AdminCategoryVO update(Long id, CategoryDTO dto);

    void enable(Long id);

    void disable(Long id);

    void delete(Long id);
}
