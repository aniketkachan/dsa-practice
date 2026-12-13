package com.wise.practice.tokenmanager;

public record AccessToken(String value,
                          long expiresInSeconds) {
}
