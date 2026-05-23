package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.MerchantChatSendDTO;
import com.xiaoyangtuo.o2o.entity.ChatMessage;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.entity.User;
import com.xiaoyangtuo.o2o.mapper.ChatMessageMapper;
import com.xiaoyangtuo.o2o.mapper.UserMapper;
import com.xiaoyangtuo.o2o.service.MerchantChatService;
import com.xiaoyangtuo.o2o.vo.MerchantChatConversationVO;
import com.xiaoyangtuo.o2o.vo.MerchantChatMessageVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class MerchantChatServiceImpl implements MerchantChatService {

    private final ChatMessageMapper chatMessageMapper;
    private final UserMapper userMapper;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantChatServiceImpl(ChatMessageMapper chatMessageMapper,
                                   UserMapper userMapper,
                                   MerchantDataSupport merchantDataSupport) {
        this.chatMessageMapper = chatMessageMapper;
        this.userMapper = userMapper;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    public List<MerchantChatConversationVO> conversations() {
        Long merchantId = merchantDataSupport.currentMerchantId();
        Shop shop = merchantDataSupport.getCurrentShop();

        List<ChatMessage> messages = chatMessageMapper.selectList(new LambdaQueryWrapper<ChatMessage>()
                .eq(ChatMessage::getMerchantId, merchantId)
                .orderByDesc(ChatMessage::getCreateTime));

        Map<Long, List<ChatMessage>> grouped = messages.stream()
                .collect(Collectors.groupingBy(ChatMessage::getUserId, LinkedHashMap::new, Collectors.toList()));

        List<Long> userIds = new ArrayList<>(grouped.keySet());
        Map<Long, User> userMap = userIds.isEmpty()
                ? Map.of()
                : userMapper.selectBatchIds(userIds).stream()
                .collect(Collectors.toMap(User::getId, u -> u));

        List<MerchantChatConversationVO> result = new ArrayList<>();
        for (Map.Entry<Long, List<ChatMessage>> entry : grouped.entrySet()) {
            Long userId = entry.getKey();
            List<ChatMessage> userMessages = entry.getValue();
            ChatMessage last = userMessages.get(0);

            User user = userMap.get(userId);
            MerchantChatConversationVO vo = new MerchantChatConversationVO();
            vo.setUserId(userId);
            vo.setUserName(user != null ? user.getUsername() : "用户" + userId);
            vo.setUserAvatar(user != null ? user.getAvatar() : null);
            vo.setShopId(shop != null ? shop.getId() : last.getShopId());
            vo.setLastMessage(last.getContent());
            vo.setLastMessageRole(last.getFromRole());
            vo.setLastMessageTime(last.getCreateTime());
            vo.setUnreadCount((int) userMessages.stream()
                    .filter(m -> "user".equals(m.getFromRole()) && Integer.valueOf(0).equals(m.getReadStatus()))
                    .count());
            result.add(vo);
        }

        result.sort(Comparator.comparing(MerchantChatConversationVO::getLastMessageTime,
                Comparator.nullsLast(Comparator.reverseOrder())));
        return result;
    }

    @Override
    public List<MerchantChatMessageVO> list(Long userId, Long shopId) {
        Long merchantId = merchantDataSupport.currentMerchantId();
        if (shopId != null) {
            merchantDataSupport.requireShopOwned(merchantId, shopId);
        }
        return chatMessageMapper.selectList(new LambdaQueryWrapper<ChatMessage>()
                        .eq(ChatMessage::getMerchantId, merchantId)
                        .eq(ChatMessage::getUserId, userId)
                        .eq(shopId != null, ChatMessage::getShopId, shopId)
                        .orderByAsc(ChatMessage::getCreateTime))
                .stream()
                .map(merchantDataSupport::toMerchantChatMessageVO)
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantChatMessageVO send(Long userId, MerchantChatSendDTO dto) {
        Long merchantId = merchantDataSupport.currentMerchantId();
        Shop shop = merchantDataSupport.requireShopOwned(merchantId, dto.getShopId());
        ChatMessage message = new ChatMessage();
        message.setUserId(userId);
        message.setMerchantId(merchantId);
        message.setShopId(shop.getId());
        message.setFromRole(Constants.CHAT_ROLE_MERCHANT);
        message.setContent(dto.getContent().trim());
        message.setReadStatus(0);
        chatMessageMapper.insert(message);
        return merchantDataSupport.toMerchantChatMessageVO(message);
    }
}
