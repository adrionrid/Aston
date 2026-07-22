package org.adrionrid.aston.task4;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LivelockExample {
    private static final Lock LOCK_A = new ReentrantLock();
    private static final Lock LOCK_B = new ReentrantLock();

    public static void main(String[] args) {
        new Thread(() -> process(LOCK_A, LOCK_B), "Worker-1").start();
        new Thread(() -> process(LOCK_B, LOCK_A), "Worker-2").start();
    }

    private static void process(Lock first, Lock second) {
        while (true) {
            if (first.tryLock()) {
                try {
                    try {
                        TimeUnit.MILLISECONDS.sleep(10);
                    } catch (InterruptedException e) {
                        return;
                    }
                    
                    if (second.tryLock()) {
                        try {
                            break;
                        } finally {
                            second.unlock();
                        }
                    }
                    System.out.println(Thread.currentThread().getName() + " уступает замок...");
                } finally {
                    first.unlock();
                }
            }
            try {
                TimeUnit.MILLISECONDS.sleep(10);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
