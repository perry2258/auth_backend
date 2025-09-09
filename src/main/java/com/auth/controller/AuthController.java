package com.auth.controller;

import com.auth.common.result.Result;
import com.auth.dto.response.UserVO;
import com.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 认证控制器
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/user-info")
    public Result<UserVO> getCurrentUser() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            
            if (authentication == null || !authentication.isAuthenticated()) {
                return Result.error(401, "用户未认证");
            }

            // 简化实现，直接返回测试用户
            String username = "admin";
            
            UserVO user = userService.getUserByUsername(username);
            if (user == null) {
                return Result.error(404, "用户不存在");
            }

            return Result.success(user);
        } catch (Exception e) {
            log.error("获取当前用户信息失败", e);
            return Result.error("获取用户信息失败：" + e.getMessage());
        }
    }

    @PostMapping("/logout")
    public Result<Void> logout(HttpServletRequest request) {
        try {
            // 清除SecurityContext
            SecurityContextHolder.clearContext();
            
            return Result.successWithData("退出成功", null);
        } catch (Exception e) {
            log.error("用户退出失败", e);
            return Result.error("退出失败：" + e.getMessage());
        }
    }

    @GetMapping("/check-token")
    public Result<Boolean> checkToken() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            boolean isValid = authentication != null && authentication.isAuthenticated();
            return Result.success(isValid);
        } catch (Exception e) {
            log.error("检查Token有效性失败", e);
            return Result.error("检查Token失败：" + e.getMessage());
        }
    }
}