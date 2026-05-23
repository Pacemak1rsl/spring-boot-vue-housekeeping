package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.SystemConfigDTO;
import com.xiaoyangtuo.o2o.entity.SystemConfig;
import com.xiaoyangtuo.o2o.mapper.SystemConfigMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminSettingsService;
import com.xiaoyangtuo.o2o.vo.AdminSettingsVO;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminSettingsServiceImpl implements AdminSettingsService {

    private static final String SETTINGS_KEY = "admin:settings";

    private final SystemConfigMapper systemConfigMapper;
    private final StringRedisTemplate stringRedisTemplate;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminSettingsServiceImpl(SystemConfigMapper systemConfigMapper,
                                    StringRedisTemplate stringRedisTemplate,
                                    AdminDataSupport adminDataSupport,
                                    AdminLogService adminLogService) {
        this.systemConfigMapper = systemConfigMapper;
        this.stringRedisTemplate = stringRedisTemplate;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public AdminSettingsVO getSettings() {
        return buildSettingsVO(systemConfigMapper.selectList(new LambdaQueryWrapper<SystemConfig>()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminSettingsVO saveSettings(List<SystemConfigDTO> dtos) {
        for (SystemConfigDTO dto : dtos) {
            SystemConfig config = systemConfigMapper.selectOne(new LambdaQueryWrapper<SystemConfig>()
                    .eq(SystemConfig::getConfigKey, dto.getConfigKey())
                    .last("limit 1"));
            if (config == null) {
                config = new SystemConfig();
                config.setConfigKey(dto.getConfigKey());
            }
            config.setConfigValue(dto.getConfigValue());
            config.setConfigGroup(dto.getConfigGroup());
            config.setDescription(dto.getDescription());
            if (config.getId() == null) {
                systemConfigMapper.insert(config);
            } else {
                systemConfigMapper.updateById(config);
            }
            stringRedisTemplate.opsForHash().put(SETTINGS_KEY, dto.getConfigKey(), dto.getConfigValue() == null ? "" : dto.getConfigValue());
        }
        adminLogService.record("系统配置", "保存", "更新系统配置项", Constants.LOG_RESULT_SUCCESS);
        return getSettings();
    }

    @Override
    public Map<String, Object> getOptions() {
        return adminDataSupport.buildAdminOptions();
    }

    private AdminSettingsVO buildSettingsVO(List<SystemConfig> configs) {
        Map<String, String> map = new LinkedHashMap<>();
        for (SystemConfig config : configs) {
            map.put(config.getConfigKey(), config.getConfigValue());
            stringRedisTemplate.opsForHash().put(SETTINGS_KEY, config.getConfigKey(), config.getConfigValue() == null ? "" : config.getConfigValue());
        }
        AdminSettingsVO vo = new AdminSettingsVO();
        vo.setPlatformName(map.get("platform_name"));
        vo.setPlatformLogo(map.get("platform_logo"));
        vo.setCustomerPhone(map.get("customer_service_phone"));
        vo.setDefaultCity(map.get("default_city"));
        vo.setServiceAgreement(map.get("service_agreement"));
        vo.setPrivacyPolicy(map.get("privacy_policy"));
        vo.setPaymentConfigPlaceholder(map.get("payment_config_placeholder"));
        vo.setMapConfigPlaceholder(map.get("map_api_key"));
        vo.setSmsConfigPlaceholder(map.get("sms_config_placeholder"));
        vo.setRedisEnabled(Boolean.parseBoolean(map.getOrDefault("redis_enabled", "true")));
        vo.setAutoCancelMinutes(parseInt(map.get("order_auto_cancel_minutes"), 30));
        vo.setMerchantAuditEnabled(Boolean.parseBoolean(map.getOrDefault("merchant_audit_enabled", "true")));
        vo.setServiceAuditEnabled(Boolean.parseBoolean(map.getOrDefault("service_audit_enabled", "true")));
        vo.setWechatPayEnabled(Boolean.parseBoolean(map.getOrDefault("wechat_pay_enabled", "false")));
        vo.setItems(configs.stream().map(item -> {
            Map<String, Object> config = new LinkedHashMap<>();
            config.put("configKey", item.getConfigKey());
            config.put("configValue", item.getConfigValue());
            config.put("configGroup", item.getConfigGroup());
            config.put("description", item.getDescription());
            return config;
        }).toList());
        return vo;
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return value == null ? defaultValue : Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }
}
