package com.wise.practice.tokenmanager;

import java.time.Clock;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

public class TokenManager {
    private final TokenProvider tokenProvider;
    private volatile Token tokenCache;
    private final Clock clock;
    private ReentrantLock lock;
    // Add your fields and constructors
    public TokenManager(TokenProvider tokenProvider, Clock clock) {
        this.tokenProvider = tokenProvider;
        if (clock != null){
            this.clock = clock;
        }else {
            this.clock = Clock.systemUTC();
        }

        lock = new ReentrantLock();
    }

    public String getToken() throws Exception {

        Token cached = tokenCache;
        if (cached != null
            && cached.getExpiryTimeMillis() - (10*1000) > clock.millis()){
            return cached.getAccessToken().value();
        }

        lock.lock();
        try {
            //After getting lock, check again with existing cached token.
            cached = tokenCache;
            if (cached != null
                    && cached.getExpiryTimeMillis()- (10*1000) > clock.millis()){
                return cached.getAccessToken().value();
            }

            // Fetch latest token
            AccessToken accessToken;
            try{
                accessToken = tokenProvider.fetchToken();
            } catch (Exception e) {
                throw new TokenProviderException("Issue with TokenProvider service",e);
            }
            if (accessToken == null || accessToken.value() == null || accessToken.value().isBlank() ) {
                throw new IllegalArgumentException("Invalid token.");
            }
            if (accessToken.expiresInSeconds() <= 0){
                throw new IllegalArgumentException("Non positive expiredInSeconds");
            }

            long expiryTimeInMilis = Math.addExact(clock.millis(),
                    Math.multiplyExact( accessToken.expiresInSeconds(), 1000L) );

            tokenCache  = new Token(accessToken, expiryTimeInMilis);

            return accessToken.value();
        }finally {
            lock.unlock();
        }

    }

    public class TokenProviderException extends  RuntimeException {
        TokenProviderException(String message){
            super(message);
        }
        TokenProviderException (String message, Throwable cause){
            super (message, cause);
        }
    }
}



