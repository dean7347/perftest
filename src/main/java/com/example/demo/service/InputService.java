package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class InputService {
    int testNumber=0; // 테스트용으로 상태를 가지는것으로 설정

    public void plusTask(){
        testNumber+=1;
    }
    public int getNumber(){
        return testNumber;
    }

    public void init() {
        this.testNumber=0;
    }
}
