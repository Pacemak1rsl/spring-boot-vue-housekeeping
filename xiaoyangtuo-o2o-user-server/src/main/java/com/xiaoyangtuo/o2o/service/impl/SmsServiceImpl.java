package com.xiaoyangtuo.o2o.service.impl;

import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.service.SmsService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

@Service
public class SmsServiceImpl implements SmsService {

    private static final Pattern PHONE_PATTERN = Pattern.compile("^1\\d{10}$");

    private final RedisTemplate<String, Object> redisTemplate;

    public SmsServiceImpl(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public void sendCode(String phone, String scene) {
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            throw new BusinessException("手机号格式不正确");
        }
        if (StringUtils.isBlank(scene)) {
            throw new BusinessException("短信场景不能为空");
        }
        redisTemplate.opsForValue().set(buildKey(scene, phone), Constants.SMS_FIXED_CODE, 5, TimeUnit.MINUTES);
    }

    @Override
    public void validateCode(String phone, String scene, String code) {
        Object cached = redisTemplate.opsForValue().get(buildKey(scene, phone));
        if (cached == null) {
            throw new BusinessException("验证码已过期，请重新发送");
        }
        if (!StringUtils.equals(String.valueOf(cached), code)) {
            throw new BusinessException("验证码错误");
        }
    }

    private String buildKey(String scene, String phone) {
        return "sms:" + scene + ":" + phone;
    }
}
