package com.latihan.demo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

// Stempel @Component agar satpam ini aktif di markas
@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        // 1. Cek isi saku pengunjung (Cari tulisan "Authorization" di Header Postman)
        final String authHeader = request.getHeader("Authorization");
        String username = null;
        String jwt = null;

        // 2. Tiket JWT standar industri selalu diawali dengan kata "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            jwt = authHeader.substring(7); // Potong kata "Bearer "-nya, ambil tiket aslinya
            try {
                username = jwtUtil.extractUsername(jwt); // Suruh mesin ngebaca nama di tiket
            } catch (Exception e) {
                System.out.println("Lapor! Ada pengunjung bawa tiket palsu atau kadaluarsa!");
            }
        }

        // 3. Kalau namanya terbaca dan pengunjung belum masuk markas...
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Validasi keaslian tiket
            if (jwtUtil.validateToken(jwt, username)) {
                // Tiket Valid! Kasih stempel "LULUS SENSOR"
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        username, null, new ArrayList<>());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Bukakan pintu gerbang untuk pengunjung ini
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // 4. Lanjutkan perjalanan pengunjung ke Controller (Resepsionis)
        filterChain.doFilter(request, response);
    }
}