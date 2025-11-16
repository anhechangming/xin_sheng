package com.six.xin_sheng.Response;

import lombok.Data;

/**
 * 全局统一响应类
 */
@Data
public class Result<T> {
    // 状态码：200成功，400参数错误，401未登录，403无权限，500服务器错误
    private int code;
    // 提示信息
    private String msg;
    // 响应数据（成功时返回，失败可null）
    private T data;

    public Result() {
    }

    public Result(int code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    // 成功响应（带数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 成功响应（无数据）
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 失败响应（自定义提示）
    public static <T> Result<T> fail(String msg) {
        return new Result<>(500, msg, null);
    }

    // 失败响应（自定义状态码+提示）
    public static <T> Result<T> fail(int code, String msg) {
        return new Result<>(code, msg, null);
    }
}