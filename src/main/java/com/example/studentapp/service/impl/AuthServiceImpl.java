package com.example.studentapp.service.impl;

import com.example.studentapp.service.AuthService;
import com.example.studentapp.vo.CaptchaVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    private static final String CAPTCHA_PREFIX = "captcha:login:";
    private static final String LOGIN_TOKEN_PREFIX = "login:token:";

    @Override
    public CaptchaVO generateCaptcha(String uuid) {
        String code = String.format("%06d", (int) (Math.random() * 1_000_000));
        String key = CAPTCHA_PREFIX + uuid;

        stringRedisTemplate.opsForValue()
                .set(key, code, 120, TimeUnit.SECONDS);

        return new CaptchaVO(code);
    }

    @Override
    public boolean verifyCaptcha(String uuid, String captcha) {
        String key = CAPTCHA_PREFIX + uuid;

        String cacheCode = stringRedisTemplate.opsForValue().get(key);

        if (cacheCode == null) {
            return false;
        }

        // 一次性验证码：无论成功失败都删
        stringRedisTemplate.delete(key);

        return cacheCode.equals(captcha);
    }

    @Override
    public void saveLoginToken(Long userId, String token) {
        stringRedisTemplate.opsForValue()
                .set(LOGIN_TOKEN_PREFIX + userId, token);
    }

    @Override
    public void removeLoginToken(Long userId) {
        stringRedisTemplate.delete(LOGIN_TOKEN_PREFIX + userId);
    }
}
