package com.example.studentapp.dto;

public class Result<T> {

    private int code;
    private String message;
    private T data;

    public Result() {
    }

    public Result(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    /* ================= 成功返回 ================= */

    public static <T> Result<T> success(T data) {
        return new Result<>(200, "success", data);
    }

    public static Result<Void> success() {
        return new Result<>(200, "success", null);
    }

    /* ================= 失败返回（关键） ================= */

    // ✅ 已有 or 必须有
    public static <T> Result<T> fail(int code, String message, T data) {
        return new Result<>(code, message, data);
    }

    // ✅ 新增：你现在正缺的
    public static Result<Void> fail(int code, String message) {
        return new Result<>(code, message, null);
    }

    // （可选）兼容旧代码
    public static Result<Void> fail(String message) {
        return new Result<>(400, message, null);
    }

    /* ================= getter / setter ================= */

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
