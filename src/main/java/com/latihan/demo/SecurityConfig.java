package com.latihan.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

// Stempel bahwa ini adalah Dokumen Konfigurasi Keamanan Markas
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // 1. Matikan pertahanan jadul (CSRF) karena kita sekarang pakai teknologi JWT masa kini
                .csrf(csrf -> csrf.disable())

                // 2. ATURAN PINTU GERBANG:
                .authorizeHttpRequests(auth -> auth
                        // Pintu khusus untuk bikin tiket (Login) DIBUKA UNTUK UMUM!
                        .requestMatchers("/auth/login").permitAll()

                        // Sisa pintu lainnya (VGA, Merk, dll) WAJIB BAWA TIKET JWT!
                        .anyRequest().authenticated()
                )

                // 3. Matikan sistem memori server (Stateless), biar server nggak berat nginget-nginget tamu
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 4. Tempatkan Satpam JWT kita persis di barisan paling depan sebelum masuk markas!
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}