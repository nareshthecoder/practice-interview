package com.wisssin;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class CardThreadSequencer {

    public static void main(String[] args) throws InterruptedException {
        int rounds = 3;

        System.out.println("=== Solution 1: Semaphore ===");
        runWithSemaphore(rounds);

        System.out.println("\n=== Solution 2: wait/notifyAll ===");
        runWithWaitNotify(rounds);

        System.out.println("\n=== Solution 3: ReentrantLock + Condition ===");
        runWithLockCondition(rounds);
    }

    private static void runWithSemaphore(int rounds) throws InterruptedException {
        Semaphore distributeTurn = new Semaphore(1);
        Semaphore rearrangeTurn = new Semaphore(0);
        Semaphore printTurn = new Semaphore(0);

        Thread t2 = new Thread(() -> run(rounds, distributeTurn, rearrangeTurn, "T2: distribute card"));
        Thread t3 = new Thread(() -> run(rounds, rearrangeTurn, printTurn,      "T3: rearrange card "));
        Thread t1 = new Thread(() -> run(rounds, printTurn,     distributeTurn, "T1: print card     "));

        t2.start();
        t3.start();
        t1.start();

        t2.join();
        t3.join();
        t1.join();
    }

    private static void run(int rounds, Semaphore mine, Semaphore next, String label) {
        try {
            for (int i = 1; i <= rounds; i++) {
                mine.acquire();
                System.out.println(label + " [round " + i + "]");
                next.release();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void runWithWaitNotify(int rounds) throws InterruptedException {
        WaitNotifySequencer sequencer = new WaitNotifySequencer();

        Thread t2 = new Thread(() -> sequencer.run(rounds, 2, 3, "T2: distribute card"));
        Thread t3 = new Thread(() -> sequencer.run(rounds, 3, 1, "T3: rearrange card "));
        Thread t1 = new Thread(() -> sequencer.run(rounds, 1, 2, "T1: print card     "));

        t2.start();
        t3.start();
        t1.start();

        t2.join();
        t3.join();
        t1.join();
    }

    private static void runWithLockCondition(int rounds) throws InterruptedException {
        LockConditionSequencer sequencer = new LockConditionSequencer();

        Thread t2 = new Thread(() -> sequencer.run(rounds, 2, 3, sequencer.c2, sequencer.c3, "T2: distribute card"));
        Thread t3 = new Thread(() -> sequencer.run(rounds, 3, 1, sequencer.c3, sequencer.c1, "T3: rearrange card "));
        Thread t1 = new Thread(() -> sequencer.run(rounds, 1, 2, sequencer.c1, sequencer.c2, "T1: print card     "));

        t2.start();
        t3.start();
        t1.start();

        t2.join();
        t3.join();
        t1.join();
    }

    private static class WaitNotifySequencer {
        private final Object monitor = new Object();
        private int turn = 2;

        private void run(int rounds, int myTurn, int nextTurn, String label) {
            for (int i = 1; i <= rounds; i++) {
                synchronized (monitor) {
                    while (turn != myTurn) {
                        try {
                            monitor.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    System.out.println(label + " [round " + i + "]");
                    turn = nextTurn;
                    monitor.notifyAll();
                }
            }
        }
    }

    private static class LockConditionSequencer {
        private final ReentrantLock lock = new ReentrantLock();
        private final Condition c1 = lock.newCondition();
        private final Condition c2 = lock.newCondition();
        private final Condition c3 = lock.newCondition();
        private int turn = 2;

        private void run(int rounds, int myTurn, int nextTurn, Condition mine, Condition next, String label) {
            for (int i = 1; i <= rounds; i++) {
                lock.lock();
                try {
                    while (turn != myTurn) {
                        mine.await();
                    }
                    System.out.println(label + " [round " + i + "]");
                    turn = nextTurn;
                    next.signal();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                } finally {
                    lock.unlock();
                }
            }
        }
    }
}