package com.example.demo.service;

import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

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

    public void IOTask() {
        File file = new File("temp.txt");
        try {
            // 파일이 존재하면 처음에 삭제
            if (file.exists()) {
                file.delete();
            }
            // append 모드로 1바이트 쓰기
            try (FileWriter fw = new FileWriter(file, true)) {
                fw.write("1");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public void BigIOTask() {
        File file = new File("temp.txt");
        try {
            // 파일 초기화는 한 번만 수행하는게 좋음
            if (!file.exists()) {
                file.createNewFile();
            }
            // 1KB 데이터 생성
            char[] data = new char[1024];
            Arrays.fill(data, '1');

            try (FileWriter fw = new FileWriter(file, true)) { // append 모드
                fw.write(data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
