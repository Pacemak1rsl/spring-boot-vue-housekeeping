package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.vo.AdminDashboardVO;
import com.xiaoyangtuo.o2o.vo.AdminStatisticsVO;

public interface AdminStatisticsService {

    AdminDashboardVO dashboardOverview();

    AdminDashboardVO dashboardCharts();

    AdminStatisticsVO overview();

    AdminStatisticsVO charts();
}
