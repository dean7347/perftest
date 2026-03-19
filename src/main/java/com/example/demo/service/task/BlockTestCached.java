package com.example.demo.service.task;


import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BlockTestCached {
    public static void main(String[] args) throws Exception {
        int taskCount = 100000;

        // CachedThreadPool 사용
        ExecutorService executor = Executors.newCachedThreadPool();
        CountDownLatch latch = new CountDownLatch(taskCount);

        long start = System.currentTimeMillis();

        for (int i = 0; i < taskCount; i++) {
            final int idx = i;
            executor.submit(() -> {
                try {
                    System.out.println("Task " + idx + " 시작: " + System.currentTimeMillis());
                    Thread.sleep(1000); // 블로킹 I/O처럼 1초 대기
                    System.out.println("Task " + idx + " 끝: " + System.currentTimeMillis());
                } catch (InterruptedException e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        executor.shutdown();

        long end = System.currentTimeMillis();
        System.out.println("총 소요시간(Cached): " + (end - start) + " ms");
    }
}