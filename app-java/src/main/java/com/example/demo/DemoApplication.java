package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/auth")
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> body) {
        String user = body.get("user");
        String pass = body.get("password");
        if ("admin".equals(user) && "1234".equals(pass)) {
            return ResponseEntity.ok(Map.of("status", "success", "token", "abc123token"));
        } else {
            return ResponseEntity.status(401).body(Map.of("status", "unauthorized"));
        }
    }
}
