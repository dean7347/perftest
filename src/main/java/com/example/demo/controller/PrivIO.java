package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
@RestController
public class PrivIO {

    private static final int THREAD_COUNT = 2000;
    private static final int FILE_SIZE = 50 * 1024; // 50KB

    @GetMapping("/fixedIO")
    public String fixedIO() throws Exception {
        long start = System.currentTimeMillis();
        CountDownLatch latch = new CountDownLatch(THREAD_COUNT);

        ExecutorService es = Executors.newFixedThreadPool(700);
        for (int i = 0; i < THREAD_COUNT; i++) {
            final int idx = i;
            es.submit(() -> {
                try {
                    File file = new File("f_temp_" + idx + ".txt");
                    if (file.exists()) file.delete();

                    char[] data = new char[FILE_SIZE];
                    Arrays.fill(data, '1');

                    try (FileWriter fw = new FileWriter(file)) {
                        fw.write(data);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        es.shutdown();

        long end = System.currentTimeMillis();
        return "FixedThreadPool : " + (end - start) + " ms";
    }

    @GetMapping("/cachedIO")
    public String cachedIO() throws Exception {
        long start = System.currentTimeMillis();
        CountDownLatch latch = new CountDownLatch(THREAD_COUNT);

        // CachedThreadPool 생성
        ExecutorService es = Executors.newCachedThreadPool();

        for (int i = 0; i < THREAD_COUNT; i++) {
            final int idx = i;
            es.submit(() -> {
                try {
                    File file = new File("c_temp_" + idx + ".txt");
                    if (file.exists()) file.delete();

                    char[] data = new char[FILE_SIZE];
                    Arrays.fill(data, '1');

                    try (FileWriter fw = new FileWriter(file)) {
                        fw.write(data);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                } finally {
                    latch.countDown();
                }
            });
        }

        latch.await();
        es.shutdown();

        long end = System.currentTimeMillis();
        return "CachedThreadPool : " + (end - start) + " ms";
    }

    @GetMapping("/virtualIO")
    public String virtualIO() throws Exception {
        long start = System.currentTimeMillis();
        CountDownLatch latch = new CountDownLatch(THREAD_COUNT);

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < THREAD_COUNT; i++) {
                final int idx = i;
                executor.submit(() -> {
                    try {
                        File file = new File("v_temp_" + idx + ".txt");
                        if (file.exists()) file.delete();

                        char[] data = new char[FILE_SIZE];
                        Arrays.fill(data, '1');

                        try (FileWriter fw = new FileWriter(file)) {
                            fw.write(data);
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    } finally {
                        latch.countDown();
                    }
                });
            }
            latch.await();
        }

        long end = System.currentTimeMillis();
        return "VirtualThread : " + (end - start) + " ms";
    }
}