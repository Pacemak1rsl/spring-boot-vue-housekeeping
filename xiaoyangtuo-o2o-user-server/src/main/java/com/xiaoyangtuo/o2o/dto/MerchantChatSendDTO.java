package com.xiaoyangtuo.o2o.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class MerchantChatSendDTO {

    @NotNull(message = "店铺编号不能为空")
    private Long shopId;

    @NotBlank(message = "消息内容不能为空")
    private String content;
}
