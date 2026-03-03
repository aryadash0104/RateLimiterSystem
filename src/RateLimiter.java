import java.util.HashMap;
import java.util.Map;

public class RateLimiter {

    private Map<String, TokenBucket> clients;

    private final int MAX_REQUESTS = 1000;
    private final long ONE_HOUR = 60 * 60 * 1000;

    public RateLimiter() {
        clients = new HashMap<>();
    }

    public synchronized String checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId,
                new TokenBucket(MAX_REQUESTS, ONE_HOUR));

        TokenBucket bucket = clients.get(clientId);

        if (bucket.allowRequest()) {
            return "Allowed. Remaining requests: "
                    + bucket.getRemainingTokens();
        } else {
            return "Denied. Rate limit exceeded. Try again later.";
        }
    }

    public String getRateLimitStatus(String clientId) {

        TokenBucket bucket = clients.get(clientId);

        if (bucket == null) {
            return "Client not found.";
        }

        return "Remaining requests: "
                + bucket.getRemainingTokens()
                + " / " + MAX_REQUESTS;
    }
}
