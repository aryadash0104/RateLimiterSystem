public class TokenBucket {

    private int tokens;
    private final int maxTokens;
    private final long refillIntervalMillis;
    private long lastRefillTime;

    public TokenBucket(int maxTokens, long refillIntervalMillis) {
        this.maxTokens = maxTokens;
        this.refillIntervalMillis = refillIntervalMillis;
        this.tokens = maxTokens;
        this.lastRefillTime = System.currentTimeMillis();
    }

    public synchronized boolean allowRequest() {

        refillTokens();

        if (tokens > 0) {
            tokens--;
            return true;
        }

        return false;
    }

    private void refillTokens() {

        long now = System.currentTimeMillis();

        if (now - lastRefillTime >= refillIntervalMillis) {
            tokens = maxTokens;
            lastRefillTime = now;
        }
    }

    public int getRemainingTokens() {
        refillTokens();
        return tokens;
    }
}