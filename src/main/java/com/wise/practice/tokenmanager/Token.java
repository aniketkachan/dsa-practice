package com.wise.practice.tokenmanager;

public class Token {
    private final AccessToken accessToken;
    private final long expiryTimeMillis;

    Token (AccessToken accessToken, long expiryTimeMillis) {
        this.accessToken = accessToken;
        this.expiryTimeMillis = expiryTimeMillis;
    }

    public AccessToken getAccessToken() {
        return accessToken;
    }

    public long getExpiryTimeMillis() {
        return expiryTimeMillis;
    }
}
