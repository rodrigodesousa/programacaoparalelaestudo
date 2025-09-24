package com.example;

import java.util.concurrent.locks.ReentrantLock;

public class Main {
    private static Integer count = 50;
    private static final ReentrantLock lock = new ReentrantLock();
    public static void main(String[] args) throws InterruptedException {
        //ThreadLocal<Integer> threadLocalCounter = ThreadLocal.withInitial(() -> count);
        Thread thread = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("This is a thread1 running.");
                for(int i = 0; i < 100; i++){
                    lock.lock();
                    try{
                        count++;
                    } finally{
                        lock.unlock();
                    }
                }
                System.out.println(count);
            }
        });
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                System.out.println("This is a thread2 running.");
                for(int i = 0; i < 100; i++){
                    lock.lock();
                    try{
                        count++;
                    } finally{
                        lock.unlock();
                    }
                }
                System.out.println(count);
            }
        });
        thread.start();
        thread2.start();
        thread2.join();
        thread.join();
        System.out.println(count);
    }
}
