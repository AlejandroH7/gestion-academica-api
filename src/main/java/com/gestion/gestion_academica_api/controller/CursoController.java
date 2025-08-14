package com.gestion.gestion_academica_api.controller;

import com.gestion.gestion_academica_api.domain.model.Curso;
import com.gestion.gestion_academica_api.dto.CursoDTO;
import com.gestion.gestion_academica_api.service.CursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }

    // ============ GET (DTOs) ============
    // GET /api/cursos?nombre=datos&creditos=4
    @GetMapping
    public List<CursoDTO> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) Short creditos) {
        return service.listarDTO(nombre, creditos);
    }

    // GET /api/cursos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<CursoDTO> obtenerPorId(@PathVariable String id) {
        return service.buscarDTOporId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ============ POST (Entidad) ============
    @PostMapping
    public ResponseEntity<Curso> crear(@RequestBody Curso curso) {
        Curso creado = service.crear(curso);
        return ResponseEntity.created(URI.create("/api/cursos/" + creado.getCodCurso()))
                .body(creado);
    }

    // ============ PUT (Entidad) ============
    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable String id, @RequestBody Curso curso) {
        return service.actualizar(id, curso)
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
