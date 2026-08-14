package com.nek.desafio.repository;

import com.nek.desafio.model.UsuarioSkill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioSkillRepository extends JpaRepository<UsuarioSkill, Integer> {

    List<UsuarioSkill> findByUsuario_Id(Integer usuarioId);
}