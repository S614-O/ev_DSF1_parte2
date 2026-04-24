package com.example.certamen.service.serviceImpl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;

import com.example.certamen.dto.estudianteRequestDTO;
import com.example.certamen.dto.estudianteResponseDTO;
import com.example.certamen.model.Estudiante;
import com.example.certamen.repository.estudianteRepository;
import com.example.certamen.service.estudianteService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class estudianteServiceImpl implements estudianteService{
    
    private final estudianteRepository repository;

    private estudianteResponseDTO entidadDto (Estudiante estudiantes){
        return estudianteResponseDTO.builder()
        .id(estudiantes.getId())
        .nombreAlumno(estudiantes.getNombreAlumno())
        .rutAlumno(estudiantes.getRutAlumno())
        .cursoAlumno(estudiantes.getCursoAlumno())
        .estadoRegistro(estudiantes.getEstadoRegistro())
        .fechaAsociada(estudiantes.getFechaAsociada())
        .categoria(estudiantes.getCategoria())
        .build();
    }

    private Estudiante dtoEntidad(estudianteRequestDTO requestDTO){
        Estudiante est = new Estudiante();
        est.setNombreAlumno(requestDTO.getNombreAlumno());
        est.setRutAlumno(requestDTO.getRutAlumno());
        est.setCursoAlumno(requestDTO.getCursoAlumno());
        est.setEstadoRegistro(requestDTO.getEstadoRegistro());
        est.setFechaAsociada(requestDTO.getFechaAsociada());
        est.setCategoria(requestDTO.getCategoria());
        return est;
        
    }
    
    @Override
    public Page<estudianteResponseDTO> listarEstudiantes(Pageable pageable) {
        Page<Estudiante> p = repository.findAll(pageable);
        return p.map(this::entidadDto);
    }

    @Override
    public estudianteResponseDTO buscarId(Long id) {
        Estudiante estudiante = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Id no encontrado"));
        return entidadDto(estudiante);
    }

    @Override
    public void eliminarEstudiante(Long id) {
        if(!repository.existsById(id)){
            throw new RuntimeException("id NO encontrado");
        }
        repository.deleteById(id);
    }

    @Override
    public estudianteResponseDTO actualizarEstudiante(long id, estudianteRequestDTO requestDTO) {
        validar(requestDTO);
        Estudiante estudiante = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Id no encontrado"));
        estudiante.setNombreAlumno(requestDTO.getNombreAlumno());
        estudiante.setRutAlumno(requestDTO.getRutAlumno());
        estudiante.setEstadoRegistro(requestDTO.getEstadoRegistro());
        estudiante.setFechaAsociada(requestDTO.getFechaAsociada());
        estudiante.setCategoria(requestDTO.getCategoria());
        return entidadDto(estudiante);

    }

    @Override
    public estudianteResponseDTO buscarRutEstudiante(String rutEstudiante) {
        Estudiante estudiante = repository.findByRutAlumno(rutEstudiante)
        .orElseThrow(() -> new RuntimeException("Rut no encotrado"));
        return entidadDto(estudiante);
    }

    @Override
    public estudianteResponseDTO crearEstudiante(estudianteRequestDTO requestDTO) {
        validar(requestDTO);
        Estudiante e = dtoEntidad(requestDTO);
        Estudiante eGuardado = repository.save(e);
        return entidadDto(eGuardado);
    }

    private void validar(estudianteRequestDTO requestDTO){
        if(requestDTO.getNombreAlumno() == null || requestDTO.getNombreAlumno().trim().isEmpty()){
            throw new RuntimeException("El nombre es obligatorio");
        }

        if(requestDTO.getRutAlumno() == null){
            throw new RuntimeException("El rut es obligatorio");
        }
    }

}
