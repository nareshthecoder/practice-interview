package com.wisssin;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Optimized model for 10 requests where:
 * 1) Call1 and Call2 are independent.
 * 2) Call3 depends on the result of Call2.
 *
 * The class improves throughput by running independent work in parallel,
 * and only sequencing the dependent part.
 */
public class GetAPIOptimized {

    public static void main(String[] args) {
        int totalRequests = 10;

        // Size can be tuned based on API latency and host capacity.
        ExecutorService executor = Executors.newFixedThreadPool(8);
        try {
            List<CompletableFuture<RequestResult>> requestFutures = new ArrayList<>();

            for (int requestId = 1; requestId <= totalRequests; requestId++) {
                requestFutures.add(processRequest(requestId, executor));
            }

            CompletableFuture<Void> allDone =
                    CompletableFuture.allOf(requestFutures.toArray(new CompletableFuture[0]));

            allDone.join();

            System.out.println("\nFinal Results:");
            for (CompletableFuture<RequestResult> future : requestFutures) {
                System.out.println(future.join());
            }
        } finally {
            shutdownGracefully(executor);
        }
    }

    private static CompletableFuture<RequestResult> processRequest(int requestId, ExecutorService executor) {
        CompletableFuture<String> call1Future =
                CompletableFuture.supplyAsync(() -> externalCall1(requestId), executor);

        CompletableFuture<String> call2Future =
                CompletableFuture.supplyAsync(() -> externalCall2(requestId), executor);

        // Call3 starts only after Call2 completes because it depends on Call2 output.
        CompletableFuture<String> call3Future =
                call2Future.thenApplyAsync(call2Result -> externalCall3(requestId, call2Result), executor);

        return call1Future.thenCombine(call3Future,
                (call1Result, call3Result) -> new RequestResult(requestId, call1Result, call3Result))
                .exceptionally(ex ->
                        new RequestResult(requestId, "FAILED_CALL1", "FAILED_CALL3: " + ex.getMessage()));
    }

    private static String externalCall1(int requestId) {
        sleep(150);
        return "Call1Result(req=" + requestId + ")";
    }

    private static String externalCall2(int requestId) {
        sleep(200);
        return "Call2Result(req=" + requestId + ")";
    }

    private static String externalCall3(int requestId, String call2Result) {
        sleep(180);
        return "Call3Result(req=" + requestId + ", basedOn=" + call2Result + ")";
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Thread interrupted", e);
        }
    }

    private static void shutdownGracefully(ExecutorService executor) {
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

    private record RequestResult(int requestId, String call1Result, String call3Result) {
        @Override
        public String toString() {
            return "Request " + requestId + " -> " + call1Result + " | " + call3Result;
        }
    }
}

