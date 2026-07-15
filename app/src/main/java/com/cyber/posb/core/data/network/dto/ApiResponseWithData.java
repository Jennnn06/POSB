package com.cyber.posb.core.data.network.dto;

public class ApiResponseWithData<T> extends ApiResponse {
    private T data;

    public T getData() { return data; }

    public void setData(T data) { this.data = data; }
}
