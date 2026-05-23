package com.xiaoyangtuo.o2o.controller.user;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.dto.ChangePasswordDTO;
import com.xiaoyangtuo.o2o.dto.UserProfileUpdateDTO;
import com.xiaoyangtuo.o2o.service.UserProfileService;
import com.xiaoyangtuo.o2o.vo.UserProfileVO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserProfileController {

    private final UserProfileService userProfileService;

    public UserProfileController(UserProfileService userProfileService) {
        this.userProfileService = userProfileService;
    }

    @GetMapping("/profile")
    public Result<UserProfileVO> profile() {
        return Result.success(userProfileService.getProfile());
    }

    @PutMapping("/profile")
    public Result<UserProfileVO> updateProfile(@Valid @RequestBody UserProfileUpdateDTO dto) {
        return Result.success(userProfileService.updateProfile(dto));
    }

    @PutMapping("/profile/password")
    public Result<Void> updatePassword(@Valid @RequestBody ChangePasswordDTO dto) {
        userProfileService.updatePassword(dto);
        return Result.success();
    }

    @GetMapping("/dashboard")
    public Result<Map<String, Object>> dashboard() {
        return Result.success(userProfileService.getDashboard());
    }
}
