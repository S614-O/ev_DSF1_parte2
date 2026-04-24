package com.example.certamen.dto;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class estudianteRequestDTO {
    
    private String nombreAlumno;
    private String rutAlumno;
    private String cursoAlumno;
    private String estadoRegistro;
    private LocalDateTime fechaAsociada;
    private String categoria;


}
