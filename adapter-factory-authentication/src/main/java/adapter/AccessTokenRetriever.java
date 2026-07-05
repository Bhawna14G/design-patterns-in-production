package adapter;

import model.AccessToken;

public interface AccessTokenRetriever {
    AccessToken getAccessToken(String token);
}
