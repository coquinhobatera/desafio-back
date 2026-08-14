package com.nek.desafio.controller;

import com.nek.desafio.dto.response.UsuarioSkillResponse;
import com.nek.desafio.service.UsuarioSkillService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@SecurityRequirement(name = "bearerAuth")
public class UsuarioSkillController {

    private final UsuarioSkillService usuarioSkillService;

    public UsuarioSkillController(
            UsuarioSkillService usuarioSkillService) {

        this.usuarioSkillService = usuarioSkillService;
    }

    // Listar as skills do usuário autenticado
    @GetMapping("/me/skills")
    public List<UsuarioSkillResponse> listarMinhasSkills(
            Authentication authentication) {

        String login = authentication.getName();

        return usuarioSkillService.listarSkillsPorLogin(login);
    }

    // Listar skills pelo ID
    @GetMapping("/{usuarioId}/skills")
    public List<UsuarioSkillResponse> listarSkills(
            @PathVariable Integer usuarioId) {

        return usuarioSkillService.listarSkillsDoUsuario(
                usuarioId
        );
    }

    @PostMapping("/{usuarioId}/skills/{skillId}")
    public UsuarioSkillResponse associarSkill(
            @PathVariable Integer usuarioId,
            @PathVariable Integer skillId,
            @RequestParam String level) {

        return usuarioSkillService.associarSkill(
                usuarioId,
                skillId,
                level
        );
    }

    @PostMapping("/me/skills/{skillId}")
    public UsuarioSkillResponse associarMinhaSkill(
            @PathVariable Integer skillId,
            @RequestParam String level,
            Authentication authentication) {

        String login = authentication.getName();

        return usuarioSkillService.associarSkillPorLogin(
                login,
                skillId,
                level
        );
    }

    @PutMapping("/skills/{usuarioSkillId}")
    public UsuarioSkillResponse atualizarLevel(
            @PathVariable Integer usuarioSkillId,
            @RequestParam String level,
            Authentication authentication) {

        String login = authentication.getName();

        return usuarioSkillService.atualizarLevelSkill(
                usuarioSkillId,
                level,
                login
        );
    }

    @DeleteMapping("/skills/{usuarioSkillId}")
    public void excluirSkill(
            @PathVariable Integer usuarioSkillId,
            Authentication authentication) {

        String login = authentication.getName();

        usuarioSkillService.excluirSkillDoUsuario(
                usuarioSkillId,
                login
        );
    }
}