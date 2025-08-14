package com.gestion.gestion_academica_api.service;

import com.gestion.gestion_academica_api.domain.model.Estudiante;
import com.gestion.gestion_academica_api.domain.repository.EstudianteRepository;
import com.gestion.gestion_academica_api.dto.EstudianteDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    private final EstudianteRepository repository;

    public EstudianteService(EstudianteRepository repository) {
        this.repository = repository;
    }

    // ===== CRUD (Entidad) =====
    public Estudiante crear(Estudiante e) {
        return repository.save(e);
    }

    public List<Estudiante> listarTodos() {
        return repository.findAll();
    }

    public Optional<Estudiante> buscarPorId(String id) {
        return repository.findById(id);
    }

    public Optional<Estudiante> actualizar(String id, Estudiante e) {
        return repository.findById(id).map(existente -> {
            existente.setNombre(e.getNombre());
            existente.setApellido(e.getApellido());
            existente.setFechaNacimiento(e.getFechaNacimiento());
            return repository.save(existente);
        });
    }

    public boolean eliminar(String id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    // ===== Util / Conversión a DTO =====
    private int calcularEdad(LocalDate fn) {
        return Period.between(fn, LocalDate.now()).getYears();
    }

    private EstudianteDTO toDTO(Estudiante e) {
        String nombreCompleto = e.getNombre() + " " + e.getApellido();
        Integer edad = e.getFechaNacimiento() != null ? calcularEdad(e.getFechaNacimiento()) : null;
        return new EstudianteDTO(e.getCarnet(), nombreCompleto, edad);
    }

    // ===== Listado con filtros opcionales (DTO) =====
    public List<EstudianteDTO> listarDTO(String apellido, String nombre) {
        if (apellido != null && !apellido.isBlank()) {
            return repository.findByApellidoIgnoreCaseContaining(apellido)
                    .stream().map(this::toDTO).toList();
        }
        if (nombre != null && !nombre.isBlank()) {
            return repository.findByNombreIgnoreCaseContaining(nombre)
                    .stream().map(this::toDTO).toList();
        }
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public Optional<EstudianteDTO> buscarDTOporId(String id) {
        return repository.findById(id).map(this::toDTO);
    }
}
