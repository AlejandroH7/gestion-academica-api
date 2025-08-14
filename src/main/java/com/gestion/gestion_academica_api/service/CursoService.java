package com.gestion.gestion_academica_api.service;

import com.gestion.gestion_academica_api.domain.model.Curso;
import com.gestion.gestion_academica_api.domain.repository.CursoRepository;
import com.gestion.gestion_academica_api.dto.CursoDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    // ===== CRUD (Entidad) =====
    public Curso crear(Curso c) {
        return repository.save(c);
    }

    public List<Curso> listarTodos() {
        return repository.findAll();
    }

    public Optional<Curso> buscarPorId(String id) {
        return repository.findById(id);
    }

    public Optional<Curso> actualizar(String id, Curso c) {
        return repository.findById(id).map(existente -> {
            existente.setNombre(c.getNombre());
            existente.setCreditos(c.getCreditos());
            existente.setCodPrerequisito(c.getCodPrerequisito());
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
    private CursoDTO toDTO(Curso c) {
        return new CursoDTO(c.getCodCurso(), c.getNombre(), c.getCreditos(), c.getCodPrerequisito());
    }

    // ===== Listado con filtros opcionales (DTO) =====
    public List<CursoDTO> listarDTO(String nombre, Short creditos) {
        if (nombre != null && !nombre.isBlank()) {
            return repository.findByNombreIgnoreCaseContaining(nombre)
                    .stream().map(this::toDTO).toList();
        }
        if (creditos != null) {
            return repository.findByCreditos(creditos)
                    .stream().map(this::toDTO).toList();
        }
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public Optional<CursoDTO> buscarDTOporId(String id) {
        return repository.findById(id).map(this::toDTO);
    }
}

