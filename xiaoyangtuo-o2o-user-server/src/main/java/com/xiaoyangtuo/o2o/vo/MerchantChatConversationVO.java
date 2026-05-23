package com.xiaoyangtuo.o2o.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MerchantChatConversationVO {

    private Long userId;
    private String userName;
    private String userAvatar;
    private Long shopId;
    private String lastMessage;
    private String lastMessageRole;
    private LocalDateTime lastMessageTime;
    private Integer unreadCount;
}
