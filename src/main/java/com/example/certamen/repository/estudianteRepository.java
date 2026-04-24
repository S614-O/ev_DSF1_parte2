package com.example.certamen.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.certamen.model.Estudiante;


public interface estudianteRepository extends JpaRepository<Estudiante, Long>{
    Optional<Estudiante> findByRutAlumno(String rutAlumno);
}
