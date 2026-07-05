package adapter;

import client.GrpcAuthService;
import model.AccessToken;

public class GrpcAccessTokenAdapter implements AccessTokenRetriever{

    private final GrpcAuthService grpcAuthService;

    public GrpcAccessTokenAdapter(GrpcAuthService grpcAuthService){
        this.grpcAuthService = grpcAuthService;
    }

    @Override
    public AccessToken getAccessToken(String token) {
        System.out.println("gRPC Adapter: translating request...");
        return grpcAuthService.retrieveAccessToken(token);
    }
}
