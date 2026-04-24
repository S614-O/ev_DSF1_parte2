package com.example.certamen.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.certamen.dto.estudianteRequestDTO;
import com.example.certamen.dto.estudianteResponseDTO;
import com.example.certamen.service.estudianteService;

import lombok.RequiredArgsConstructor;




@RestController
@RequestMapping("/api/estudiantes")
@RequiredArgsConstructor

public class estudianteController {
    private final estudianteService estudianteService;

    @PostMapping("/crear")
    public ResponseEntity<estudianteResponseDTO> crear (@RequestBody estudianteRequestDTO requestDTO){
        estudianteResponseDTO eCreando = estudianteService.crearEstudiante(requestDTO);
        return new ResponseEntity<>(eCreando,HttpStatus.CREATED);
    }

    @GetMapping("/listar")
    public ResponseEntity<Page<estudianteResponseDTO>> listarEst (Pageable pageable){
        return ResponseEntity.ok(estudianteService.listarEstudiantes(pageable));
    }

    @GetMapping("/rut/{rutAlumno}")
    public ResponseEntity<estudianteResponseDTO> buscarRut(@PathVariable String rutAlumno){
        return ResponseEntity.ok(estudianteService.buscarRutEstudiante(rutAlumno));
    }

    @PutMapping("/{id}")
    public ResponseEntity<estudianteResponseDTO> actualizar(@PathVariable Long id, @RequestBody estudianteRequestDTO requestDTO){
        estudianteResponseDTO act = estudianteService.actualizarEstudiante(id, requestDTO);
        return ResponseEntity.ok(act);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        estudianteService.eliminarEstudiante(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<estudianteResponseDTO> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(estudianteService.buscarId(id));

    }

}
