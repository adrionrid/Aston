package org.adrionrid.aston.task4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AlternateOutput {
    private static final Lock LOCK = new ReentrantLock();
    private static final Condition CONDITION = LOCK.newCondition();
    private static boolean isFirstTurn = true;

    public static void main(String[] args) {
        new Thread(() -> print(true, "1")).start();
        new Thread(() -> print(false, "2")).start();
    }

    private static void print(boolean myTurn, String value) {
        try {
            while (true) {
                LOCK.lock();
                try {
                    while (isFirstTurn != myTurn) {
                        CONDITION.await();
                    }
                    System.out.print(value + " ");
                    isFirstTurn = !isFirstTurn;
                    CONDITION.signalAll();
                } finally {
                    LOCK.unlock();
                }
                TimeUnit.MILLISECONDS.sleep(150);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
