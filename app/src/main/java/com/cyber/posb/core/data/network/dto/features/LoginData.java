package com.cyber.posb.core.data.network.dto.features;

import com.cyber.posb.core.data.network.dto.ApiResponse;

public class LoginData extends ApiResponse {
    private String username;
    private String token;
    private String branch_db;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getBranch_db() { return branch_db; }
    public void setBranch_db(String branch_db) { this.branch_db = branch_db; }
}