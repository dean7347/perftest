package com.example.demo.controller;

import com.example.demo.service.InputService;
import com.example.demo.service.task.BlockTestVirtual;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
public class InputTestController {
    private final InputService inputService;
    private final BlockTestVirtual blockTestVirtual;
    public InputTestController(InputService inputService, BlockTestVirtual blockTestVirtual) {
        this.inputService = inputService;
        this.blockTestVirtual = blockTestVirtual;
    }

    @GetMapping("/test")
    public synchronized String test(){
        inputService.plusTask();
        return "tt";
    }
    @GetMapping("/vitest")
    public void vitest() throws Exception {
        blockTestVirtual.tttt();
    }

    @GetMapping("/number")
    public int getNumber(){
        return inputService.getNumber();
    }
    @PostMapping("/initialize")
    public void init(){
        inputService.init();
    }

    @GetMapping("/single")
    public void single() {
        for (int i = 0; i < 1000; i++) {
            inputService.plusTask();
        }
    }

    @GetMapping("/multi")
    public String multi() throws Exception {
        int threadCount = 100_000;

        long start = System.currentTimeMillis();

        ExecutorService es = Executors.newFixedThreadPool(700);
        CountDownLatch latch = new CountDownLatch(threadCount);

        for (int i = 0; i < threadCount; i++) {
            es.submit(() -> {
                inputService.plusTask();
                latch.countDown();
            });
        }

        latch.await();
        es.shutdown();

        long end = System.currentTimeMillis();
        int result=inputService.getNumber();
        inputService.init();
        return "결과: " + result + ", 소요시간: " + (end - start) + " ms";
    }

    @GetMapping("/multi2")
    public String multi2() throws Exception {
        int threadCount = 100_000;

        long start = System.currentTimeMillis();

        CountDownLatch latch = new CountDownLatch(threadCount);

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < threadCount; i++) {
                executor.submit(() -> {
                    inputService.plusTask();
                    latch.countDown();
                });
            }
            latch.await();
        }

        long end = System.currentTimeMillis();
        int result=inputService.getNumber();
        inputService.init();
        return "결과: " + result + ", 소요시간: " + (end - start) + " ms";
    }

    @GetMapping("/cache")
    public String cache() throws Exception {
        int threadCount = 100_000;

        long start = System.currentTimeMillis();

        ExecutorService es = Executors.newCachedThreadPool(); // 캐시드 스레드 풀
        CountDownLatch latch = new CountDownLatch(threadCount);

        for (int i = 0; i < threadCount; i++) {
            es.submit(() -> {
                inputService.plusTask();
                latch.countDown();
            });
        }

        latch.await();
        es.shutdown();

        long end = System.currentTimeMillis();
        int result = inputService.getNumber();
        inputService.init();
        return "결과: " + result + ", 소요시간: " + (end - start) + " ms";
    }
}
