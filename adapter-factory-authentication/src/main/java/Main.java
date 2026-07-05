import adapter.AccessTokenRetriever;
import adapter.GrpcAccessTokenAdapter;
import adapter.ThriftAccessTokenAdapter;
import client.GrpcAuthService;
import client.LegacyAuthService;
import factory.AccessTokenRetrieverFactory;
import util.FeatureFlag;
import validator.AccessTokenValidator;

public class Main {
    public static void main(String [] args){

        FeatureFlag featureFlag = new FeatureFlag(true);

        LegacyAuthService legacyAuthService = new LegacyAuthService();
        GrpcAuthService grpcAuthService = new GrpcAuthService();

        AccessTokenRetriever thriftAdapter =
                new ThriftAccessTokenAdapter(legacyAuthService);

        AccessTokenRetriever grpcAdapter =
                new GrpcAccessTokenAdapter(grpcAuthService);

        AccessTokenRetrieverFactory accessTokenRetrieverFactory = new AccessTokenRetrieverFactory(
                featureFlag,
                grpcAdapter,
                thriftAdapter
        );

        AccessTokenRetriever accessTokenRetriever = accessTokenRetrieverFactory.getRetriever();

        AccessTokenValidator accessTokenValidator = new AccessTokenValidator(accessTokenRetriever);
        accessTokenValidator.validate("ABC123");
    }
}
