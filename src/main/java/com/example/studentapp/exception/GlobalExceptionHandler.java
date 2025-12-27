package com.example.studentapp.exception;

import com.example.studentapp.common.Result;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.servlet.http.HttpServletRequest;

/**
 * 全局异常处理器
 * 统一异常出口
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * ========= 1️⃣ 业务异常（400） =========
     */
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleBusinessException(
            BusinessException ex,
            HttpServletRequest request) {

        return Result.fail(ex.getCode(), ex.getMessage());
    }

    /**
     * ========= 2️⃣ 未登录（401） =========
     */
    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public Result<Void> handleUnauthorizedException(
            UnauthorizedException ex) {

        return Result.fail(401, ex.getMessage());
    }

    /**
     * ========= 3️⃣ 无权限（403） =========
     */
    @ExceptionHandler(ForbiddenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public Result<Void> handleForbiddenException(
            ForbiddenException ex) {

        return Result.fail(403, ex.getMessage());
    }

    /**
     * ========= 4️⃣ 参数校验异常（400） =========
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Result<Void> handleValidationException(
            MethodArgumentNotValidException ex) {

        String msg = ex.getBindingResult()
                .getFieldError()
                .getDefaultMessage();

        return Result.fail(400, msg);
    }

    /**
     * ========= 5️⃣ Redis / 数据访问异常（500） =========
     */
    @ExceptionHandler({
            RedisConnectionFailureException.class,
            DataAccessException.class
    })
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleRedisException(Exception ex) {

        return Result.fail(500, "系统繁忙，请稍后再试");
    }

    /**
     * ========= 6️⃣ 兜底异常（500） =========
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result<Void> handleException(Exception ex) {

        // 真实项目可加日志
        ex.printStackTrace();

        return Result.fail(500, "系统异常");
    }
}
