package com.nek.desafio.service;

import com.nek.desafio.dto.request.LoginRequest;
import com.nek.desafio.model.Usuario;
import com.nek.desafio.repository.UsuarioRepository;
import com.nek.desafio.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public String autenticar(LoginRequest request) {

        Usuario usuario = usuarioRepository
                .findByLogin(request.getLogin())
                .orElseThrow(() ->
                        new RuntimeException("Login ou senha inválidos"));

        if (!passwordEncoder.matches(
                request.getSenha(),
                usuario.getSenha())) {

            throw new RuntimeException("Login ou senha inválidos");
        }

        return jwtUtil.generateToken(usuario.getLogin());
    }
}