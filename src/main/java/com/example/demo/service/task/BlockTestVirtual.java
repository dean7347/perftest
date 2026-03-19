package com.example.demo.service.task;

import org.springframework.stereotype.Service;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
@Service
public class BlockTestVirtual {
    public  void tttt() throws Exception {
        int taskCount = 100000;

        CountDownLatch latch = new CountDownLatch(taskCount);

        long start = System.currentTimeMillis();

        // Virtual Thread Executor
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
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

            latch.await(); // 모든 작업 완료 대기
        }

        long end = System.currentTimeMillis();
        System.out.println("총 소요시간(VirtualThread): " + (end - start) + " ms");
    }
}