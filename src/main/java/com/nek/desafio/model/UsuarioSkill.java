package com.nek.desafio.model;

import jakarta.persistence.*;

@Entity
@Table(
    name = "usuario_skill",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_usuario_skill",
            columnNames = {"usuario_id", "skill_id"}
        )
    }
)
public class UsuarioSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "usuario_skill_seq")
    @SequenceGenerator(
        name = "usuario_skill_seq",
        sequenceName = "sq_usuario_skill",
        allocationSize = 1
    )
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    @Column(nullable = false, length = 50)
    private String level;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Skill getSkill() {
        return skill;
    }

    public void setSkill(Skill skill) {
        this.skill = skill;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}