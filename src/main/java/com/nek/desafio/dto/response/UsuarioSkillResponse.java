package com.nek.desafio.dto.response;

public class UsuarioSkillResponse {

    private Integer id;
    private String level;
    private SkillResponse skill;
    private UsuarioResponse usuario;

    public UsuarioSkillResponse(
            Integer id,
            String level,
            SkillResponse skill,
            UsuarioResponse usuario) {

        this.id = id;
        this.level = level;
        this.skill = skill;
        this.usuario = usuario;
    }

    public Integer getId() {
        return id;
    }

    public String getLevel() {
        return level;
    }

    public SkillResponse getSkill() {
        return skill;
    }

    public UsuarioResponse getUsuario() {
        return usuario;
    }
}