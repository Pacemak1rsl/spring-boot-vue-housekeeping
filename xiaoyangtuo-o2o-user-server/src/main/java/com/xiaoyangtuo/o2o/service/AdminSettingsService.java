package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.SystemConfigDTO;
import com.xiaoyangtuo.o2o.vo.AdminSettingsVO;

import java.util.List;
import java.util.Map;

public interface AdminSettingsService {

    AdminSettingsVO getSettings();

    AdminSettingsVO saveSettings(List<SystemConfigDTO> dtos);

    Map<String, Object> getOptions();
}
