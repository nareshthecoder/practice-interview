package com.wisssin;

import java.util.HashMap;
import java.util.Map;

public class TransactionStatusDemo {

    public static void main(String[] args) {
        InMemoryTransactionRepository repository = new InMemoryTransactionRepository();
        FakeTransactionStatusApiClient apiClient = new FakeTransactionStatusApiClient();
        TransactionStatusService statusService = new TransactionStatusService(repository, apiClient);

        repository.save("TXN-100", TransactionStatus.SUCCESS);
        repository.save("TXN-200", null);

        System.out.println("TXN-100 -> " + statusService.getStatusByTransactionId("TXN-100"));
        System.out.println("TXN-200 -> " + statusService.getStatusByTransactionId("TXN-200"));
        System.out.println("TXN-300 -> " + statusService.getStatusByTransactionId("TXN-300"));
        System.out.println("TXN-999 -> " + statusService.getStatusByTransactionId("TXN-999"));
    }

    enum TransactionStatus {
        PENDING,
        SUCCESS,
        FAILED,
        UNKNOWN
    }

    static class TransactionStatusService {
        private final InMemoryTransactionRepository repository;
        private final FakeTransactionStatusApiClient apiClient;

        TransactionStatusService(InMemoryTransactionRepository repository, FakeTransactionStatusApiClient apiClient) {
            this.repository = repository;
            this.apiClient = apiClient;
        }

        public TransactionStatus getStatusByTransactionId(String transactionId) {
            if (transactionId == null || transactionId.isBlank()) {
                throw new IllegalArgumentException("transactionId cannot be null or blank");
            }

            TransactionStatus localStatus = repository.findStatusById(transactionId);
            if (localStatus != null) {
                return localStatus;
            }

            TransactionStatus apiStatus = apiClient.fetchStatus(transactionId);
            TransactionStatus finalStatus = apiStatus != null ? apiStatus : TransactionStatus.UNKNOWN;

            // Write back so next read does not need an API call.
            repository.save(transactionId, finalStatus);
            return finalStatus;
        }
    }

    static class InMemoryTransactionRepository {
        private final Map<String, TransactionStatus> localStore = new HashMap<>();

        public TransactionStatus findStatusById(String transactionId) {
            return localStore.get(transactionId);
        }

        public void save(String transactionId, TransactionStatus status) {
            localStore.put(transactionId, status);
        }
    }

    static class FakeTransactionStatusApiClient {
        private final Map<String, TransactionStatus> remoteStore = new HashMap<>();

        FakeTransactionStatusApiClient() {
            remoteStore.put("TXN-200", TransactionStatus.PENDING);
            remoteStore.put("TXN-300", TransactionStatus.FAILED);
            remoteStore.put("TXN-999", null);
        }

        public TransactionStatus fetchStatus(String transactionId) {
            System.out.println("Fetching from API for " + transactionId);
            return remoteStore.get(transactionId);
        }
    }
}

