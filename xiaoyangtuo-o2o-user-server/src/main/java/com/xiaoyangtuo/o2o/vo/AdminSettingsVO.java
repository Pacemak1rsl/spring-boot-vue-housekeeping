package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class AdminSettingsVO {

    private String platformName;
    private String platformLogo;
    private String customerPhone;
    private String defaultCity;
    private String serviceAgreement;
    private String privacyPolicy;
    private String paymentConfigPlaceholder;
    private String mapConfigPlaceholder;
    private String smsConfigPlaceholder;
    private Boolean redisEnabled;
    private Integer autoCancelMinutes;
    private Boolean merchantAuditEnabled;
    private Boolean serviceAuditEnabled;
    private Boolean wechatPayEnabled;
    private List<Map<String, Object>> items;
}
