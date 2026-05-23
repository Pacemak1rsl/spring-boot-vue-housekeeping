package com.xiaoyangtuo.o2o.service;

public interface SmsService {

    void sendCode(String phone, String scene);

    void validateCode(String phone, String scene, String code);
}
