package com.nek.desafio.service;

import com.nek.desafio.dto.request.CadastroUsuarioRequest;
import com.nek.desafio.dto.response.UsuarioResponse;
import com.nek.desafio.exception.UsuarioAlreadyExistsException;
import com.nek.desafio.model.Usuario;
import com.nek.desafio.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse cadastrar(CadastroUsuarioRequest request) {

        if (usuarioRepository.existsByLogin(request.getLogin())) {
            throw new UsuarioAlreadyExistsException(
                    "Login já cadastrado"
            );
        }

        Usuario usuario = new Usuario();

        usuario.setLogin(request.getLogin());

        String senhaCriptografada =
                passwordEncoder.encode(request.getSenha());

        usuario.setSenha(senhaCriptografada);

        Usuario salvo = usuarioRepository.save(usuario);

        return new UsuarioResponse(
                salvo.getId(),
                salvo.getLogin()
        );
    }
}