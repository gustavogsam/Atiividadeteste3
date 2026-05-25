package com.example.SistemaLogin.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true, nullable = false)
    private String login;
    @Column(nullable = false)
    private String senha;
   
    private int tentativasLogin = 0;

    private boolean bloqueado = false;

    public enum NivelUsuario {
    ADMIN,
    GERENTE,
    CLIENTE
    }


    @Enumerated(EnumType.STRING)
    private NivelUsuario nivel;
}
