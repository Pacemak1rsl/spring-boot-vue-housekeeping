package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.UserLoginDTO;
import com.xiaoyangtuo.o2o.dto.UserRegisterDTO;
import com.xiaoyangtuo.o2o.service.UserAuthService;
import com.xiaoyangtuo.o2o.vo.LoginVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user/auth")
public class UserAuthController {

    private final UserAuthService userAuthService;

    public UserAuthController(UserAuthService userAuthService) {
        this.userAuthService = userAuthService;
    }

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody UserRegisterDTO dto) {
        userAuthService.register(dto);
        return Result.success();
    }

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid @RequestBody UserLoginDTO dto) {
        return Result.success(userAuthService.login(dto));
    }

    @PostMapping("/logout")
    public Result<Void> logout() {
        userAuthService.logout();
        return Result.success();
    }

    @GetMapping("/session")
    public Result<Map<String, Object>> session() {
        return Result.success(userAuthService.getSession());
    }
}
