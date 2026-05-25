package com.example.SistemaLogin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SistemaLogin.model.Usuario;
import com.example.SistemaLogin.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private AuthService authService;

    public Usuario registrarUsuario(Usuario usuario) {
        
        validarDadosUsuario(usuario);
        
        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(usuario.getNome());
        novoUsuario.setLogin(usuario.getLogin());
        novoUsuario.setSenha(usuario.getSenha());
        novoUsuario.setNivel(usuario.getNivel());
        novoUsuario.setBloqueado(false);
        novoUsuario.setTentativasLogin(0);
        
        return usuarioRepository.save(novoUsuario);
    }

    public void validarDadosUsuario(Usuario usuario) {
        
        // Validar nome
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        
        if (usuario.getNome().length() < 3) {
            throw new IllegalArgumentException("Nome deve ter no mínimo 3 caracteres");
        }
        
        // Validar login
        if (usuario.getLogin() == null || usuario.getLogin().isBlank()) {
            throw new IllegalArgumentException("Login não pode ser vazio");
        }
        
        if (usuario.getLogin().length() < 3) {
            throw new IllegalArgumentException("Login deve ter no mínimo 3 caracteres");
        }
        
        if (usuario.getLogin().contains(" ")) {
            throw new IllegalArgumentException("Login não pode conter espaços");
        }
        
        // Verificar se login já existe
        if (usuarioRepository.findByLogin(usuario.getLogin()).isPresent()) {
            throw new IllegalArgumentException("Login já está em uso");
        }
        
        // Validar senha
        if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
            throw new IllegalArgumentException("Senha não pode ser vazia");
        }
        
        if (!authService.validarSenha(usuario.getSenha())) {
            throw new IllegalArgumentException("Senha inválida. Deve ter entre 10 e 12 caracteres com letra, número e caractere especial (!@#$%&*())");
        }
        
        // Validar nível
        if (usuario.getNivel() == null) {
            throw new IllegalArgumentException("Nível de acesso é obrigatório");
        }
    }
    
    public Usuario mostrarUsuario() {
        return usuarioRepository.findAll().stream().findFirst().orElse(null);
    }
}
