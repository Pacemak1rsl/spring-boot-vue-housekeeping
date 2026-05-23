package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ChatSendDTO;
import com.xiaoyangtuo.o2o.service.UserChatService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user/chat")
public class UserChatController {

    private final UserChatService userChatService;

    public UserChatController(UserChatService userChatService) {
        this.userChatService = userChatService;
    }

    @GetMapping("/{shopId}")
    public Result<Map<String, Object>> list(@PathVariable Long shopId) {
        return Result.success(userChatService.list(shopId));
    }

    @PostMapping("/{shopId}/send")
    public Result<Map<String, Object>> send(@PathVariable Long shopId, @Valid @RequestBody ChatSendDTO dto) {
        return Result.success(userChatService.send(shopId, dto));
    }
}
