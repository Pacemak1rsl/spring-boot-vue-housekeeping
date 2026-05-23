package com.xiaoyangtuo.o2o.controller.merchant;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.MerchantChatSendDTO;
import com.xiaoyangtuo.o2o.service.MerchantChatService;
import com.xiaoyangtuo.o2o.vo.MerchantChatConversationVO;
import com.xiaoyangtuo.o2o.vo.MerchantChatMessageVO;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/merchant/chat")
public class MerchantChatController {

    private final MerchantChatService merchantChatService;

    public MerchantChatController(MerchantChatService merchantChatService) {
        this.merchantChatService = merchantChatService;
    }

    @GetMapping("/conversations")
    public Result<List<MerchantChatConversationVO>> conversations() {
        return Result.success(merchantChatService.conversations());
    }

    @GetMapping("/{userId}")
    public Result<List<MerchantChatMessageVO>> list(@PathVariable Long userId,
                                                    @RequestParam(required = false) Long shopId) {
        return Result.success(merchantChatService.list(userId, shopId));
    }

    @PostMapping("/{userId}/send")
    public Result<MerchantChatMessageVO> send(@PathVariable Long userId,
                                              @Valid @RequestBody MerchantChatSendDTO dto) {
        return Result.success(merchantChatService.send(userId, dto));
    }
}
