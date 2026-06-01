package com.attraction.session15_bai02;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    @PostMapping("/auth/register")
    public ResponseEntity<String> register() {
        return ResponseEntity.ok("register-ok");
    }

    @PostMapping("/auth/login")
    public ResponseEntity<String> login() {
        return ResponseEntity.ok("login-ok");
    }

    @GetMapping("/secure/profile")
    public ResponseEntity<String> profile() {
        return ResponseEntity.ok("secure-profile");
    }
}

