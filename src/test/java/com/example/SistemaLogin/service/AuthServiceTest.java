package com.example.SistemaLogin.service;

import com.example.SistemaLogin.model.Usuario;
import com.example.SistemaLogin.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    UsuarioRepository repository =
            Mockito.mock(UsuarioRepository.class);

    AuthService service =
            new AuthService(repository);

    @Test
    void tentativaDeLogin() {

        Usuario usuario = new Usuario();

        usuario.setLogin("usuario");
        usuario.setSenha("@teste12345");

        Mockito.when(repository.findByLogin("usuario"))
                .thenReturn(Optional.of(usuario));

        boolean resultado =
                service.login("usuario", "@teste12345");

        assertTrue(resultado);
    }

    @Test
    void bloqueioportentativa() {

        Usuario usuario = new Usuario();

        usuario.setLogin("usuario");
        usuario.setSenha("@teste12345");

        Mockito.when(repository.findByLogin("usuario"))
                .thenReturn(Optional.of(usuario));

        assertThrows(RuntimeException.class, () -> {
            service.login("usuario", "@asd9651");
            service.login("usuario", "4123112");
            service.login("usuario", "784*1sfd");
        });
    }

     @Test
    void SenhaValida() {

        String senha = "@senha1234";

        boolean resultado =
                service.validarSenha(senha);

        assertTrue(resultado);
    }

    @Test
    void RejeicaoSenhaNula() {

        boolean resultado =
                service.validarSenha(null);

        assertFalse(resultado);
    }

    @Test
    void RejeicaoSenhaSemNumero() {

        boolean resultado =
                service.validarSenha("semnumero");

        assertFalse(resultado);
    }

    @Test
    void RejeicaoSenhaCurta() {

        boolean resultado =
                service.validarSenha("senha");

        assertFalse(resultado);
    }
}
