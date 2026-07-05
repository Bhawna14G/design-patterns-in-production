package factory;

import adapter.AccessTokenRetriever;
import util.FeatureFlag;

public class AccessTokenRetrieverFactory {

    private final FeatureFlag featureFlag;
    private final AccessTokenRetriever thriftAdapter;
    private final AccessTokenRetriever grpcAdapter;

    public AccessTokenRetrieverFactory(FeatureFlag featureFlag, AccessTokenRetriever grpcImpl, AccessTokenRetriever thriftImpl){
        this.featureFlag = featureFlag;
        this.grpcAdapter = grpcImpl;
        this.thriftAdapter = thriftImpl;
    }

    public AccessTokenRetriever getRetriever(){
        if(featureFlag.isGrpcEnabled()){
            System.out.println("Factory: Returning gRPC Adapter");
            return grpcAdapter;
        }
        System.out.println("Factory: Returning Thrift Adapter");
        return thriftAdapter;
    }

}
