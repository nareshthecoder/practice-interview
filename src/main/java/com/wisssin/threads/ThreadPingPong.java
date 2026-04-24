package com.wisssin.threads;

public class ThreadPingPong {

    public static void main(String[] args) {
        PingPong pingPong = new PingPong();
        // Number of Ping/Pong exchanges per thread.
        int rounds = 5;

        Thread pingThread = new Thread(() -> {
            for (int i = 0; i < rounds; i++) {
                pingPong.ping();
            }
        }, "PingThread");

        Thread pongThread = new Thread(() -> {
            for (int i = 0; i < rounds; i++) {
                pingPong.pong();
            }
        }, "PongThread");

        pingThread.start();
        pongThread.start();

        // Keep main alive until both worker threads finish.
        try {
            pingThread.join();
            pongThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class PingPong {

    private final Object lock = new Object();
    // true means Ping's turn, false means Pong's turn.
    private boolean pingTurn = true;

    public void ping() {
        synchronized (lock) {
            // Ping waits until it is Ping's turn.
            while (!pingTurn) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.printf("%s: Ping%n", Thread.currentThread().getName());
            pingTurn = false;
            lock.notifyAll();
        }
    }

    public void pong() {
        synchronized (lock) {
            // Pong waits until Ping finishes and hands over the turn.
            while (pingTurn) {
                try {
                    lock.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }

            System.out.printf("%s: Pong%n", Thread.currentThread().getName());
            pingTurn = true;
            lock.notifyAll();
        }
    }

}
