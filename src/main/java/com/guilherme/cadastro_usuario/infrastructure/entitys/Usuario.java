package com.guilherme.cadastro_usuario.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

//Anotaçoes do Lombok
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "usuario")
@Entity

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "nome")
    private String nome;

    @Column(name = "telefone", unique = true)
    private Integer telefone;
}

