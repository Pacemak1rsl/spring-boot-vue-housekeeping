package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.NoticeDTO;
import com.xiaoyangtuo.o2o.vo.AdminNoticeVO;

public interface AdminNoticeService {

    PageResult<AdminNoticeVO> list(String keyword, String position, String status, long page, long size);

    AdminNoticeVO create(NoticeDTO dto);

    AdminNoticeVO update(Long id, NoticeDTO dto);

    void enable(Long id);

    void disable(Long id);

    void delete(Long id);
}
