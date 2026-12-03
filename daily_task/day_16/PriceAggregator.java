
import java.util.concurrent.*;

public class PriceAggregator {

    public static int fetchPrice(String supplierName, int price, int delay)
            throws InterruptedException {

        System.out.println(supplierName + " fetching price...");

        Thread.sleep(delay);

        System.out.println(supplierName + " returned: " + price);

        return price;
    }

    public static void main(String[] args) {

        long start = System.currentTimeMillis();

        // Supplier A
        CompletableFuture<Integer> futureA =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return fetchPrice("Supplier A", 500, 2000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });

        // Supplier B
        CompletableFuture<Integer> futureB =
                CompletableFuture.supplyAsync(() -> {
                    try {
                        return fetchPrice("Supplier B", 600, 3000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });

        // Supplier C - Intentionally failing
        
CompletableFuture<Integer> futureC =
        CompletableFuture.<Integer>supplyAsync(() -> {
            try {
                System.out.println("Supplier C fetching price...");
                Thread.sleep(1000);
                throw new RuntimeException("Supplier C unavailable");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).exceptionally(ex -> {
            System.out.println("Supplier C failed: " + ex.getMessage());
            return 0;
        });


        // Wait for all suppliers
        CompletableFuture<Void> all =
                CompletableFuture.allOf(futureA, futureB, futureC);

        all.join();

        // Collect results
        int priceA = futureA.join();
        int priceB = futureB.join();
        int priceC = futureC.join();

        long end = System.currentTimeMillis();

        // Display results
        System.out.println("\n----- PRICE COMPARISON -----");

        System.out.println("Supplier A: " + priceA);
        System.out.println("Supplier B: " + priceB);
        System.out.println("Supplier C: " + priceC);

        System.out.println("Total execution time: "
                + (end - start) / 1000.0 + " seconds");
    }
}
