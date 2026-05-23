package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.ChatSendDTO;

import java.util.Map;

public interface UserChatService {

    Map<String, Object> list(Long shopId);

    Map<String, Object> send(Long shopId, ChatSendDTO dto);
}
