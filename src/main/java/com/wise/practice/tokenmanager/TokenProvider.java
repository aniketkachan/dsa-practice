package com.wise.practice.tokenmanager;

public interface TokenProvider {
    AccessToken fetchToken() throws Exception;
}

