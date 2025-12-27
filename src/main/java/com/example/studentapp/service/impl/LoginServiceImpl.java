package com.example.studentapp.service.impl;

import com.example.studentapp.service.LoginService;
import com.example.studentapp.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;


    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public Map<String, Object> login(String username, String password) {

        // 1. 真实项目中应为数据库校验
        Long userId = 1L;
        String role = "USER";

        // 2. 生成 JWT（你原来就有）
        String token = jwtUtil.generateToken(
                userId,
                username,
                role
        );

        // 3. ✅ Day 18：把登录态写入 Redis（新增）
        String redisKey = "login:token:" + token;

        Map<String, Object> loginCache = new HashMap<>();
        loginCache.put("userId", userId);
        loginCache.put("username", username);
        loginCache.put("role", role);

        redisTemplate.opsForValue().set(
                redisKey,
                loginCache,
                1,
                TimeUnit.HOURS
        );

        // 4. 返回原有结果（不改协议）
        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("userId", userId);
        result.put("username", username);
        result.put("role", role);

        return result;
    }
}
