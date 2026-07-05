package adapter;

import client.LegacyAuthService;
import model.AccessToken;

public class ThriftAccessTokenAdapter implements AccessTokenRetriever{

    private final LegacyAuthService authService;

    public ThriftAccessTokenAdapter(LegacyAuthService legacyAuthService){
        this.authService = legacyAuthService;
    }

    @Override
    public AccessToken getAccessToken(String token) {
        System.out.println("Thrift Adapter: translating request...");
        return authService.fetchToken(token);
    }
}
