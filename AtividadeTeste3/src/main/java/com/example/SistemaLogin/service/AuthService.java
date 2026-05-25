package com.example.SistemaLogin.service;
import org.springframework.stereotype.Service;

import com.example.SistemaLogin.exception.ContaBloqueadaException;
import com.example.SistemaLogin.exception.SenhaInvalidaException;
import com.example.SistemaLogin.exception.UsuarioNaoEncontradoException;
import com.example.SistemaLogin.model.Usuario;
import com.example.SistemaLogin.repository.UsuarioRepository;

@Service
public class AuthService {

    private final UsuarioRepository repository;

    public AuthService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public boolean login(String login, String senha) {

        Usuario usuario = repository.findByLogin(login)
                .orElseThrow(() ->
                        new UsuarioNaoEncontradoException("Usuário não encontrado"));

        if (usuario.isBloqueado()) {
            throw new ContaBloqueadaException("Conta bloqueada");
        }

        if (!usuario.getSenha().equals(senha)) {

            usuario.setTentativasLogin(usuario.getTentativasLogin() + 1);

            if (usuario.getTentativasLogin() >= 3) {
                usuario.setBloqueado(true);
            }

            repository.save(usuario);

            throw new SenhaInvalidaException("Senha inválida");
        }

        usuario.setTentativasLogin(0);

        repository.save(usuario);

        return true;

        
        
    }

     public boolean validarSenha(String senha) {

        if (senha == null || senha.isBlank()) {
            return false;
        }

        if (senha.length() < 10 || senha.length() > 12) {
            return false;
        }

        boolean possuiNumero = senha.matches(".*\\d.*");
        boolean possuiLetra = senha.matches(".*[a-zA-Z].*");
        boolean possuiEspecial = senha.matches(".*[!@#$%&*()].*");

        return possuiNumero && possuiLetra && possuiEspecial;
    }
}
