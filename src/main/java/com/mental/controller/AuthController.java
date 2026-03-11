package com.mental.controller;

import com.mental.common.Result;
import com.mental.dto.LoginDTO;
import com.mental.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginDTO dto) {
        return Result.success(authService.login(dto));
    }
}
