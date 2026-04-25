package com.SistemaCobranza.CobranzaP.controller;

import com.SistemaCobranza.CobranzaP.bean.dto.LoginRequest;
import com.SistemaCobranza.CobranzaP.bean.dto.LoginResponse;
import com.SistemaCobranza.CobranzaP.bean.entity.Usuario;
import com.SistemaCobranza.CobranzaP.persistence.UsuarioRepository;
import com.SistemaCobranza.CobranzaP.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {
            authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
            );
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body("Credenciales incorrectas");
        }

        Usuario u = usuarioRepository.findByUsername(req.getUsername()).orElseThrow();
        String token = jwtUtil.generateToken(u.getUsername(), u.getRol());

        return ResponseEntity.ok(new LoginResponse(
                token,
                u.getUsername(),
                u.getRol(),
                u.getNombreCompleto(),
                u.getIdUsuario()
        ));
    }
}