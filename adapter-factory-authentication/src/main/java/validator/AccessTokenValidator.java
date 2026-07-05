package validator;

import adapter.AccessTokenRetriever;
import model.AccessToken;

public class AccessTokenValidator {

    private final AccessTokenRetriever accessTokenRetriever;

    public AccessTokenValidator(AccessTokenRetriever accessTokenRetriever){
        this.accessTokenRetriever = accessTokenRetriever;
    }

    public boolean validate(String token){
        System.out.println("Validator: Requesting access token...");
        AccessToken accessToken =accessTokenRetriever.getAccessToken(token);
        System.out.println("Validator: Validating token...");

        return accessToken != null &&
                accessToken.getExpiresAt() > System.currentTimeMillis();
    }
}
