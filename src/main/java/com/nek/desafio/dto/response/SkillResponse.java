package com.nek.desafio.dto.response;

public class SkillResponse {

    private Integer id;
    private String nome;
    private String descricao;
    private String imagemUrl;

    public SkillResponse(
            Integer id,
            String nome,
            String descricao,
            String imagemUrl) {

        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.imagemUrl = imagemUrl;
    }

    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }
}