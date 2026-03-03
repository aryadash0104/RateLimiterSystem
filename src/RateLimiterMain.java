public class RateLimiterMain {

    public static void main(String[] args) {

        RateLimiter limiter = new RateLimiter();

        String client = "abc123";

        // Simulate some requests
        for (int i = 0; i < 5; i++) {
            System.out.println(limiter.checkRateLimit(client));
        }

        // Show status
        System.out.println("\nStatus:");
        System.out.println(limiter.getRateLimitStatus(client));
    }
}