package com.gestion.gestion_academica_api.controller;

import com.gestion.gestion_academica_api.domain.model.Estudiante;
import com.gestion.gestion_academica_api.dto.EstudianteDTO;
import com.gestion.gestion_academica_api.service.EstudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    private final EstudianteService service;

    public EstudianteController(EstudianteService service) {
        this.service = service;
    }

    // ============ GET (DTOs) ============
    // GET /api/estudiantes?apellido=Perez&nombre=Ana
    @GetMapping
    public List<EstudianteDTO> listar(
            @RequestParam(required = false) String apellido,
            @RequestParam(required = false) String nombre) {
        return service.listarDTO(apellido, nombre);
    }

    // GET /api/estudiantes/{id}
    @GetMapping("/{id}")
    public ResponseEntity<EstudianteDTO> obtenerPorId(@PathVariable String id) {
        return service.buscarDTOporId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ============ POST (Entidad) ============
    @PostMapping
    public ResponseEntity<Estudiante> crear(@RequestBody Estudiante estudiante) {
        Estudiante creado = service.crear(estudiante);
        return ResponseEntity.created(URI.create("/api/estudiantes/" + creado.getCarnet()))
                .body(creado);
    }

    // ============ PUT (Entidad) ============
    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizar(@PathVariable String id, @RequestBody Estudiante estudiante) {
        return service.actualizar(id, estudiante)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ============ DELETE ============
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        return service.eliminar(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
