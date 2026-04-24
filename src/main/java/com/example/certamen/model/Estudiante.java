package com.example.certamen.model;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "estudiante")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String nombreAlumno;

    @Column(nullable = false)
    private String rutAlumno;

    @Column(nullable = false)
    private String cursoAlumno;

    @Column(nullable = false)
    private String estadoRegistro;

    @Column(nullable = false)
    private LocalDateTime fechaAsociada;

    @Column(nullable = false)
    private String categoria;

}
