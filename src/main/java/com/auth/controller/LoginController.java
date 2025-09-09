package com.auth.controller;

import com.auth.common.result.Result;
import com.auth.dto.response.UserVO;
import com.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.HashMap;
import java.util.Map;

/**
 * 登录控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class LoginController {

    private final UserService userService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@Valid @RequestBody LoginRequest request) {
        try {
            // 简化的登录逻辑，实际应该验证密码
            if ("admin".equals(request.getUsername()) && "admin123456".equals(request.getPassword())) {
                UserVO user = new UserVO();
                user.setId("1");
                user.setUsername("admin");
                user.setEmail("admin@example.com");
                user.setRealName("系统管理员");
                user.setStatus(1);
                user.setIsAdmin(1);
                
                // 生成模拟token
                String token = "mock-jwt-token-" + System.currentTimeMillis();
                
                Map<String, Object> result = new HashMap<>();
                result.put("token", token);
                result.put("user", user);
                
                return Result.successWithData("登录成功", result);
            } else {
                return Result.error(401, "用户名或密码错误");
            }
        } catch (Exception e) {
            log.error("用户登录失败", e);
            return Result.error("登录失败：" + e.getMessage());
        }
    }

    /**
     * 登录请求参数
     */
    public static class LoginRequest {
        @NotBlank(message = "用户名不能为空")
        private String username;
        
        @NotBlank(message = "密码不能为空")
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }
}