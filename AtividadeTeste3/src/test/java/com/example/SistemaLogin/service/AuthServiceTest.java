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
    void deveRealizarLogin() {

        Usuario usuario = new Usuario();

        usuario.setLogin("admin");
        usuario.setSenha("123");

        Mockito.when(repository.findByLogin("admin"))
                .thenReturn(Optional.of(usuario));

        boolean resultado =
                service.login("admin", "123");

        assertTrue(resultado);
    }

    @Test
    void deveBloquearUsuarioAposTresTentativas() {

        Usuario usuario = new Usuario();

        usuario.setLogin("admin");
        usuario.setSenha("123");

        Mockito.when(repository.findByLogin("admin"))
                .thenReturn(Optional.of(usuario));

        assertThrows(RuntimeException.class, () -> {
            service.login("admin", "erro1");
            service.login("admin", "erro2");
            service.login("admin", "erro3");
        });
    }

     @Test
    void deveAceitarSenhaValida() {

        String senha = "Java@12345";

        boolean resultado =
                service.validarSenha(senha);

        assertTrue(resultado);
    }

    @Test
    void deveRejeitarSenhaNula() {

        boolean resultado =
                service.validarSenha(null);

        assertFalse(resultado);
    }

    @Test
    void deveRejeitarSenhaSemNumero() {

        boolean resultado =
                service.validarSenha("Java@Teste");

        assertFalse(resultado);
    }

    @Test
    void deveRejeitarSenhaCurta() {

        boolean resultado =
                service.validarSenha("J@1");

        assertFalse(resultado);
    }
}
