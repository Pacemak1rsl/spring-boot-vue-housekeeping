package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.vo.AdminFinanceRecordVO;
import com.xiaoyangtuo.o2o.vo.AdminFinanceSummaryVO;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface AdminFinanceService {

    AdminFinanceSummaryVO summary();

    PageResult<AdminFinanceRecordVO> records(String orderNo,
                                             Long merchantId,
                                             String payType,
                                             String financeType,
                                             LocalDate startDate,
                                             LocalDate endDate,
                                             long page,
                                             long size);

    Map<String, List<Map<String, Object>>> charts();
}
