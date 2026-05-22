package com.latihan.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        // 1. CEK KTP: Kita buat akun Jenderal sementara!
        // Syarat masuk: Username harus "ridwan" dan password "rahasia123"
        if ("ridwan".equals(request.getUsername()) && "rahasia123".equals(request.getPassword())) {

            // 2. KTP VALID! Suruh mesin cetak Gelang VIP (JWT)
            String token = jwtUtil.generateToken(request.getUsername());

            // 3. Serahkan gelang tersebut ke pengunjung dengan elegan
            Map<String, String> response = new HashMap<>();
            response.put("token", token);
            return ResponseEntity.ok(response);

        } else {
            // KTP PALSU! Tendang!
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Lapor! Username atau Password salah!");
        }
    }
}

// Cetakan khusus untuk menangkap KTP (Username & Password) dari Postman
class LoginRequest {
    private String username;
    private String password;

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}