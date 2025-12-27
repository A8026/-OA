package com.example.studentapp.controller;

import com.example.studentapp.common.Result;
import com.example.studentapp.service.AuthService;
import com.example.studentapp.util.JwtUtil;
import com.example.studentapp.vo.CaptchaVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@Api(tags = "认证接口")
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthService authService;

    /**
     * 获取登录验证码
     * GET /auth/captcha?uuid=xxxx
     */
    @ApiOperation("获取登录验证码")
    @GetMapping("/captcha")
    public Result<CaptchaVO> getCaptcha(@RequestParam String uuid) {
        return Result.success(authService.generateCaptcha(uuid));
    }

    /**
     * 登录（验证码 + JWT + 单点登录）
     */
    @ApiOperation("登录")
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> param) {

        String username = param.get("username");
        String password = param.get("password");
        String uuid = param.get("uuid");
        String captcha = param.get("captcha");

        // ① 基本参数校验
        if (username == null || password == null || uuid == null || captcha == null) {
            return Result.fail(400, "参数不完整");
        }

        // ② 校验验证码
        boolean captchaValid = authService.verifyCaptcha(uuid, captcha);
        if (!captchaValid) {
            return Result.fail(400, "验证码错误或已过期");
        }

        // ③ 账号密码校验（示例写死）
        Long userId = 1L;
        String role = "admin";

        // ④ 生成 JWT
        String token = jwtUtil.generateToken(userId, username, role);

        // ⑤ 单点登录 / 互踢
        authService.saveLoginToken(userId, token);

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);

        return Result.success(data);
    }

    /**
     * 退出登录
     * 必须携带 Authorization Header
     */
    @ApiOperation("退出登录")
    @ApiImplicitParams({
            @ApiImplicitParam(
                    name = "Authorization",
                    value = "JWT Token，格式：Bearer {token}",
                    required = true,
                    paramType = "header",
                    dataType = "string"
            )
    })
    @PostMapping("/logout")
    public Result<Void> logout(HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");

        if (userId != null) {
            authService.removeLoginToken(userId);
        }

        return Result.success();
    }
}
