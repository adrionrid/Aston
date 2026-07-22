package org.adrionrid.aston.task4;

import java.util.concurrent.TimeUnit;

public class DeadlockExample {
    private static final Object LOCK_1 = new Object();
    private static final Object LOCK_2 = new Object();

    public static void main(String[] args) {
        new Thread(() -> runTask(LOCK_1, LOCK_2), "Thread-1").start();
        new Thread(() -> runTask(LOCK_2, LOCK_1), "Thread-2").start();
    }

    private static void runTask(Object first, Object second) {
        synchronized (first) {
            System.out.println(Thread.currentThread().getName() + " взял " + first);
            try {
                TimeUnit.MILLISECONDS.sleep(50);
            } catch (InterruptedException e) {
                return;
            }
            
            synchronized (second) {
                System.out.println(Thread.currentThread().getName() + " взял " + second);
            }
        }
    }
}
