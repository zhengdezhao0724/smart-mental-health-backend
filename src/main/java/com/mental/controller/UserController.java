package com.mental.controller;

import com.mental.common.Result;
import com.mental.entity.User;
import com.mental.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserMapper userMapper;

    @GetMapping("/info")
    public Result<?> getUserInfo(@RequestParam Long userId) {
        User user = userMapper.selectById(userId);
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("id", user.getId());
        userInfo.put("username", user.getUsername());
        userInfo.put("userType", user.getUserType());
        userInfo.put("realName", user.getRealName());
        userInfo.put("avatarUrl", user.getAvatarUrl() != null ? user.getAvatarUrl() : "");
        return Result.success(userInfo);
    }
}
