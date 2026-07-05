package model;

public class AccessToken {
    private final String token;
    private final long userId;
    private final long expiresAt;

    public AccessToken(String token, long userId, long expiresAt){
        this.token = token;
        this.userId = userId;
        this.expiresAt = expiresAt;
    }

    public String getToken() {
        return token;
    }

    public long getUserId() {
        return userId;
    }

    public long getExpiresAt() {
        return expiresAt;
    }

    @Override
    public String toString() {
        return "AccessToken{" +
                "token='" + token + '\'' +
                ", userId=" + userId +
                ", expiresAt=" + expiresAt +
                '}';
    }
}
