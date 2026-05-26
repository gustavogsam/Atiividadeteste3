package com.example.SistemaLogin.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SistemaLogin.model.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByLogin(String login);
}
