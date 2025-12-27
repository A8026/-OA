package com.example.studentapp.config;

import com.example.studentapp.exception.UnauthorizedException;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.util.AntPathMatcher;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Arrays;
import java.util.List;

@Component
public class JwtAuthInterceptor implements HandlerInterceptor {

    /**
     * Ant 风格路径匹配器（支持 /** 这种写法）
     */
    private static final AntPathMatcher pathMatcher = new AntPathMatcher();

    /**
     * 白名单（无需登录即可访问）
     */
    private static final List<String> WHITE_LIST = Arrays.asList(
            // 登录相关
            "/login",
            "/logout",

            // Swagger / Knife4j
            "/v2/api-docs",
            "/v3/api-docs",
            "/swagger-resources/**",
            "/swagger-ui/**",
            "/swagger-ui.html",
            "/doc.html",
            "/webjars/**",

            // 其他公共接口（如需要）
            "/error"
    );

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        String requestUri = request.getRequestURI();

        // 1️⃣ 白名单放行
        for (String pattern : WHITE_LIST) {
            if (pathMatcher.match(pattern, requestUri)) {
                return true;
            }
        }

        // 2️⃣ 非白名单，直接判定未登录
        // （真正的 Token 校验逻辑你后面会补进来）
        throw new UnauthorizedException("未登录或 Token 缺失");
    }
}

