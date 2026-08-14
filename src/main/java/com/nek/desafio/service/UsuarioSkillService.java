package com.nek.desafio.service;

import com.nek.desafio.dto.response.SkillResponse;
import com.nek.desafio.dto.response.UsuarioResponse;
import com.nek.desafio.dto.response.UsuarioSkillResponse;
import com.nek.desafio.exception.ResourceNotFoundException;
import com.nek.desafio.model.Skill;
import com.nek.desafio.model.Usuario;
import com.nek.desafio.model.UsuarioSkill;
import com.nek.desafio.repository.SkillRepository;
import com.nek.desafio.repository.UsuarioRepository;
import com.nek.desafio.repository.UsuarioSkillRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UsuarioSkillService {

    private final UsuarioSkillRepository usuarioSkillRepository;
    private final UsuarioRepository usuarioRepository;
    private final SkillRepository skillRepository;

    public UsuarioSkillService(
            UsuarioSkillRepository usuarioSkillRepository,
            UsuarioRepository usuarioRepository,
            SkillRepository skillRepository) {

        this.usuarioSkillRepository = usuarioSkillRepository;
        this.usuarioRepository = usuarioRepository;
        this.skillRepository = skillRepository;
    }

    // 1. Listar skills pelo ID do usuário
    public List<UsuarioSkillResponse> listarSkillsDoUsuario(
            Integer usuarioId) {

        return usuarioSkillRepository
                .findByUsuario_Id(usuarioId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public UsuarioSkillResponse associarSkill(
            Integer usuarioId,
            Integer skillId,
            String level) {

        Usuario usuario = usuarioRepository
                .findById(usuarioId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuário não encontrado"));

        Skill skill = skillRepository
                .findById(skillId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Skill não encontrada"));

        UsuarioSkill usuarioSkill = new UsuarioSkill();

        usuarioSkill.setUsuario(usuario);
        usuarioSkill.setSkill(skill);
        usuarioSkill.setLevel(level);

        UsuarioSkill salvo =
                usuarioSkillRepository.save(usuarioSkill);

        return toResponse(salvo);
    }


    public UsuarioSkillResponse atualizarLevelSkill(
            Integer usuarioSkillId,
            String novoLevel,
            String login) {

        UsuarioSkill usuarioSkill = usuarioSkillRepository
                .findById(usuarioSkillId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Associação de skill não encontrada"));

        if (!usuarioSkill.getUsuario().getLogin().equals(login)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não pode alterar esta skill");
        }

        usuarioSkill.setLevel(novoLevel);

        UsuarioSkill atualizado =
                usuarioSkillRepository.save(usuarioSkill);

        return toResponse(atualizado);
    }

    public void excluirSkillDoUsuario(
            Integer usuarioSkillId,
            String login) {

        UsuarioSkill usuarioSkill = usuarioSkillRepository
                .findById(usuarioSkillId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Associação de skill não encontrada"));

        if (!usuarioSkill.getUsuario().getLogin().equals(login)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Você não pode excluir esta skill");
        }

        usuarioSkillRepository.deleteById(usuarioSkillId);
    }


    public UsuarioSkillResponse associarSkillPorLogin(
            String login,
            Integer skillId,
            String level) {

        Usuario usuario = usuarioRepository
                .findByLogin(login)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuário não encontrado"));

        Skill skill = skillRepository
                .findById(skillId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Skill não encontrada"));

        UsuarioSkill usuarioSkill = new UsuarioSkill();

        usuarioSkill.setUsuario(usuario);
        usuarioSkill.setSkill(skill);
        usuarioSkill.setLevel(level);

        UsuarioSkill salvo =
                usuarioSkillRepository.save(usuarioSkill);

        return toResponse(salvo);
    }

    public List<UsuarioSkillResponse> listarSkillsPorLogin(
            String login) {

        Usuario usuario = usuarioRepository
                .findByLogin(login)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuário não encontrado"));

        return usuarioSkillRepository
                .findByUsuario_Id(usuario.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private UsuarioSkillResponse toResponse(
            UsuarioSkill usuarioSkill) {

        Skill skill = usuarioSkill.getSkill();
        Usuario usuario = usuarioSkill.getUsuario();

        SkillResponse skillResponse = new SkillResponse(
                skill.getId(),
                skill.getNome(),
                skill.getDescricao(),
                skill.getImagemUrl()
        );

        UsuarioResponse usuarioResponse = new UsuarioResponse(
                usuario.getId(),
                usuario.getLogin()
        );

        return new UsuarioSkillResponse(
                usuarioSkill.getId(),
                usuarioSkill.getLevel(),
                skillResponse,
                usuarioResponse
        );
    }
}