package client;

import model.AccessToken;

public class GrpcAuthService {
    public AccessToken retrieveAccessToken(String bearerToken){
        System.out.println("New gRPC Auth Service: Fetching token using gRPC");
        return new AccessToken(
                bearerToken,
                101,
                System.currentTimeMillis()+3600000
        );
    }
}
