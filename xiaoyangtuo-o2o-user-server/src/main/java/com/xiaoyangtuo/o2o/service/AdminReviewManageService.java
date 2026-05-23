package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.ReviewQueryDTO;
import com.xiaoyangtuo.o2o.vo.AdminReviewVO;

public interface AdminReviewManageService {

    PageResult<AdminReviewVO> list(ReviewQueryDTO dto);

    void hide(Long id);

    void restore(Long id);
}
