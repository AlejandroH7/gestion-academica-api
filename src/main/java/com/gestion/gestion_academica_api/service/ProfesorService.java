package com.gestion.gestion_academica_api.service;

import com.gestion.gestion_academica_api.domain.model.Profesor;
import com.gestion.gestion_academica_api.domain.repository.ProfesorRepository;
import com.gestion.gestion_academica_api.dto.ProfesorDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProfesorService {

    private final ProfesorRepository repository;

    public ProfesorService(ProfesorRepository repository) {
        this.repository = repository;
    }

    // ===== CRUD (Entidad) =====
    public Profesor crear(Profesor p) {
        return repository.save(p);
    }

    public List<Profesor> listarTodos() {
        return repository.findAll();
    }

    public Optional<Profesor> buscarPorId(String id) {
        return repository.findById(id);
    }

    public Optional<Profesor> actualizar(String id, Profesor p) {
        return repository.findById(id).map(existente -> {
            existente.setNombreCompleto(p.getNombreCompleto());
            existente.setCorreo(p.getCorreo());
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

    // ===== Conversión a DTO =====
    private ProfesorDTO toDTO(Profesor p) {
        return new ProfesorDTO(p.getCodProfesor(), p.getNombreCompleto(), p.getCorreo());
    }

    // ===== Listado con filtros opcionales (DTO) =====
    public List<ProfesorDTO> listarDTO(String nombre, String dominioCorreo) {
        if (nombre != null && !nombre.isBlank()) {
            return repository.findByNombreCompletoIgnoreCaseContaining(nombre)
                    .stream().map(this::toDTO).toList();
        }
        if (dominioCorreo != null && !dominioCorreo.isBlank()) {
            return repository.findByCorreoEndingWith(dominioCorreo)
                    .stream().map(this::toDTO).toList();
        }
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public Optional<ProfesorDTO> buscarDTOporId(String id) {
        return repository.findById(id).map(this::toDTO);
    }
}
