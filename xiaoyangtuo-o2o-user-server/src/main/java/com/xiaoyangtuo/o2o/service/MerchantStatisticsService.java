package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.vo.MerchantDashboardVO;
import com.xiaoyangtuo.o2o.vo.MerchantStatisticsVO;

public interface MerchantStatisticsService {

    MerchantDashboardVO overview();

    MerchantStatisticsVO charts();
}
