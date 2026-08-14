package com.nek.desafio.dto.response;

public class UsuarioResponse {

    private Integer id;
    private String login;

    public UsuarioResponse(Integer id, String login) {
        this.id = id;
        this.login = login;
    }

    public Integer getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }
}