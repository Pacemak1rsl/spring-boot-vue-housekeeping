package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.MerchantChatSendDTO;
import com.xiaoyangtuo.o2o.vo.MerchantChatConversationVO;
import com.xiaoyangtuo.o2o.vo.MerchantChatMessageVO;

import java.util.List;

public interface MerchantChatService {

    List<MerchantChatConversationVO> conversations();

    List<MerchantChatMessageVO> list(Long userId, Long shopId);

    MerchantChatMessageVO send(Long userId, MerchantChatSendDTO dto);
}
