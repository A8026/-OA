package com.example.studentapp;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.TimeUnit;

@SpringBootTest
class RedisTemplateTest {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Test
    void testRedisBasicOps() {

        redisTemplate.opsForValue().set("day17:key", "hello redis");
        Object value = redisTemplate.opsForValue().get("day17:key");
        System.out.println("value = " + value);

        redisTemplate.expire("day17:key", 60, TimeUnit.SECONDS);
        redisTemplate.delete("day17:key");
    }
}

