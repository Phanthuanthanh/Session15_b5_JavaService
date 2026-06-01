package com.example.b5.controller;

import com.example.b5.dto.AuthRequest;
import com.example.b5.dto.AuthResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final PasswordEncoder passwordEncoder;
    private final Map<String, String> userDatabase = new ConcurrentHashMap<>();

    public AuthController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@RequestBody AuthRequest request) {
        if (userDatabase.containsKey(request.getUsername())) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(new AuthResponse("Đăng ký thất bại: Username đã tồn tại!", request.getUsername()));
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        userDatabase.put(request.getUsername(), encodedPassword);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new AuthResponse("Đăng ký thành công!", request.getUsername()));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        String storedEncodedPassword = userDatabase.get(request.getUsername());

        if (storedEncodedPassword != null && passwordEncoder.matches(request.getPassword(), storedEncodedPassword)) {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(new AuthResponse("Đăng nhập thành công!", request.getUsername()));
        }

        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .body(new AuthResponse("Đăng nhập thất bại: Sai tài khoản hoặc mật khẩu!", request.getUsername()));
    }
}