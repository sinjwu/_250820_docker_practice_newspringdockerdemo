package com.example._250820_docker_practice_newspringdockerdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {
    @GetMapping("/")
    public String hello() {
        return "Hello Docker! \uD83D\uDC33 SpringBoot가 컨테이너에서 실행 중입니다.";
    }
    @GetMapping("/health")
    public Map<String, String> health() {
        Map<String, String> response = new HashMap<>();
        response.put("app", "SpringBoot Demo");
        response.put("version", "1.0.0");
        response.put("java", System.getProperty("java.version"));
        return response;
    }
}
