package com.example.certamen.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class estudianteResponseDTO {

    private Long id;
    private String nombreAlumno;
    private String rutAlumno;
    private String cursoAlumno;
    private String estadoRegistro;
    private LocalDateTime fechaAsociada;
    private String categoria;
}
