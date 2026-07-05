package client;

import model.AccessToken;

public class LegacyAuthService {
    public AccessToken fetchToken(String authHeader){
        System.out.println("Legacy Auth Thrift Service: Fetching token using Thrift");
        return new AccessToken(
                authHeader,
                101,
                System.currentTimeMillis() + 3600000
        );
    }
}
