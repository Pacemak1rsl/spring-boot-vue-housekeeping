package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.vo.AdminLogVO;

import java.time.LocalDate;

public interface AdminLogService {

    PageResult<AdminLogVO> list(String operatorName,
                                String module,
                                String operation,
                                LocalDate startDate,
                                LocalDate endDate,
                                long page,
                                long size);

    void record(String module, String operation, String content, String result);
}
