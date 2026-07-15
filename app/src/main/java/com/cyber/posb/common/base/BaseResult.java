package com.cyber.posb.common.base;

public class BaseResult<T> {
    public enum Status { SUCCESS, ERROR, NOTHING_TO_DO }
    private final Status status;
    private final T data;
    private final String message;

    // Constructor
    private BaseResult(Status status, T data, String message) {
        this.status = status;
        this.data = data;
        this.message = message;
    }

    // Getters
    public Status getStatus() { return status; }

    public T getData() { return data; }

    public String getMessage() { return message; }

    // Success
    public static <T> BaseResult<T> success(T data, String message) {
        return new BaseResult<>(Status.SUCCESS, data, message);
    }

    public static <T> BaseResult<T> success(T data) {
        return new BaseResult<>(Status.SUCCESS, data, null);
    }

    public static <T> BaseResult<T> success(String message) {
        return new BaseResult<>(Status.SUCCESS, null, message);
    }

    public static <T> BaseResult<T> success() {
        return new BaseResult<>(Status.SUCCESS, null, null);
    }

    // Failure
    public static <T> BaseResult<T> error(String message) {
        return new BaseResult<>(Status.ERROR, null, message);
    }

    // Nothing to do
    public static <T> BaseResult<T> nothingToDo(String message) {
        return new BaseResult<>(Status.NOTHING_TO_DO, null, message);
    }

    public static <T> BaseResult<T> nothingToDo() {
        return new BaseResult<>(Status.NOTHING_TO_DO, null, null);
    }
}
