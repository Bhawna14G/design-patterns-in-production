package util;

public class FeatureFlag {

    private final boolean grpcEnabled;

    public FeatureFlag(boolean grpcEnabled){
        this.grpcEnabled = grpcEnabled;
    }

    public boolean isGrpcEnabled(){
        return grpcEnabled;
    }
}
