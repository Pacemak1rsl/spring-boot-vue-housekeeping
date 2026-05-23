package com.xiaoyangtuo.o2o.controller.common;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.SmsSendDTO;
import com.xiaoyangtuo.o2o.service.SmsService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/common/sms")
public class SmsController {

    private final SmsService smsService;

    public SmsController(SmsService smsService) {
        this.smsService = smsService;
    }

    @PostMapping("/send")
    public Result<Void> send(@Valid @RequestBody SmsSendDTO dto) {
        smsService.sendCode(dto.getPhone(), dto.getScene());
        return Result.success();
    }
}
