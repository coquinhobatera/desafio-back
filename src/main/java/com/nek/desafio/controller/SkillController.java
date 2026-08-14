package com.nek.desafio.controller;

import com.nek.desafio.model.Skill;
import com.nek.desafio.repository.SkillRepository;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/skills")
@SecurityRequirement(name = "bearerAuth")
public class SkillController {

    private final SkillRepository skillRepository;

    public SkillController(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @GetMapping
    public List<Skill> listar() {
        return skillRepository.findAll();
    }
}