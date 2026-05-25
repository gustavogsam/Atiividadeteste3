package com.example.SistemaLogin.controller;

import com.example.SistemaLogin.service.AuthService;
import com.example.SistemaLogin.service.UsuarioService;
import com.example.SistemaLogin.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final AuthService service;

    @Autowired
    private UsuarioService usuarioService;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String telaLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String login,
            @RequestParam String senha,
            Model model
    ) {

        try {

            service.login(login, senha);

            model.addAttribute("mensagem", "Login realizado!");

        } catch (Exception e) {

            model.addAttribute("erro", e.getMessage());
        }

        return "login";
    }

    @GetMapping("/registrar")
    public String telaRegistro() {
        return "register";
    }

    @PostMapping("/registrar")
    public String registrar(
            @RequestParam String nome,
            @RequestParam String login,
            @RequestParam String senha,
            @RequestParam String nivel,
            Model model
    ) {

        try {
            Usuario novoUsuario = new Usuario();
            novoUsuario.setNome(nome);
            novoUsuario.setLogin(login);
            novoUsuario.setSenha(senha);
            novoUsuario.setNivel(Usuario.NivelUsuario.valueOf(nivel));

            usuarioService.registrarUsuario(novoUsuario);

            model.addAttribute("mensagem", "Usuário registrado com sucesso! Você pode fazer login agora.");

        } catch (IllegalArgumentException e) {

            model.addAttribute("erro", e.getMessage());

        } catch (Exception e) {

            model.addAttribute("erro", "Erro ao registrar usuário: " + e.getMessage());

        }

        return "register";
    }
}
