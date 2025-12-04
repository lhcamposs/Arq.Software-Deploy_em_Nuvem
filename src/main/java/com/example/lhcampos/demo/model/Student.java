package com.example.lhcampos.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "tb_students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true)
    private String email;

    // Incorpora os campos de acessibilidade na mesma tabela do estudante
    // Facilita a consulta rápida de preferências ao carregar o perfil
    @Embedded
    private AccessibilityProfile accessibilityProfile;
}