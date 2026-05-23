package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.dto.ChatSendDTO;
import com.xiaoyangtuo.o2o.entity.ChatMessage;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.ChatMessageMapper;
import com.xiaoyangtuo.o2o.service.UserChatService;
import com.xiaoyangtuo.o2o.vo.ChatMessageVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserChatServiceImpl implements UserChatService {

    private final ChatMessageMapper chatMessageMapper;
    private final UserDataSupport userDataSupport;

    public UserChatServiceImpl(ChatMessageMapper chatMessageMapper, UserDataSupport userDataSupport) {
        this.chatMessageMapper = chatMessageMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    public Map<String, Object> list(Long shopId) {
        Long userId = userDataSupport.currentUserId();
        Shop shop = userDataSupport.requireShop(shopId);
        Merchant merchant = userDataSupport.requireMerchant(shop.getMerchantId());

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("shop", userDataSupport.toShopSummaryMap(shop, merchant));
        result.put("messages", toMessageVOs(userId, shopId));
        result.put("quickQuestions", List.of(
                "现在最早什么时候可以上门？",
                "这个价格包含哪些服务内容？",
                "支持开具发票吗？"
        ));
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> send(Long shopId, ChatSendDTO dto) {
        Long userId = userDataSupport.currentUserId();
        Shop shop = userDataSupport.requireShop(shopId);

        ChatMessage message = new ChatMessage();
        message.setUserId(userId);
        message.setMerchantId(shop.getMerchantId());
        message.setShopId(shopId);
        message.setFromRole("user");
        message.setContent(dto.getContent());
        message.setReadStatus(0);
        message.setDeleted(0);
        chatMessageMapper.insert(message);

        return list(shopId);
    }

    private List<ChatMessageVO> toMessageVOs(Long userId, Long shopId) {
        return chatMessageMapper.selectList(new LambdaQueryWrapper<ChatMessage>()
                        .eq(ChatMessage::getUserId, userId)
                        .eq(ChatMessage::getShopId, shopId)
                        .orderByAsc(ChatMessage::getCreateTime))
                .stream()
                .map(item -> {
                    ChatMessageVO vo = new ChatMessageVO();
                    vo.setId(item.getId());
                    vo.setSender("user".equals(item.getFromRole()) ? "user" : "shop");
                    vo.setContent(item.getContent());
                    vo.setCreateTime(item.getCreateTime());
                    vo.setReadStatus(item.getReadStatus());
                    return vo;
                })
                .toList();
    }
}
