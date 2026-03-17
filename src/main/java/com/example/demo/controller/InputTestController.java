package com.example.demo.controller;

import com.example.demo.service.InputService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InputTestController {
    private final InputService inputService;
    public InputTestController(InputService inputService) {
        this.inputService = inputService;
    }

    @GetMapping("/test")
    public synchronized String test(){
        inputService.plusTask();
        return "tt";
    }

    @GetMapping("/number")
    public int getNumber(){
        return inputService.getNumber();
    }
    @PostMapping("/initialize")
    public void init(){
        inputService.init();
    }
}
