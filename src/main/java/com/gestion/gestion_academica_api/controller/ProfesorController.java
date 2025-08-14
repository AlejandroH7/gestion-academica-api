package com.gestion.gestion_academica_api.controller;

import com.gestion.gestion_academica_api.domain.model.Profesor;
import com.gestion.gestion_academica_api.dto.ProfesorDTO;
import com.gestion.gestion_academica_api.service.ProfesorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/profesores")
public class ProfesorController {

    private final ProfesorService service;

    public ProfesorController(ProfesorService service) {
        this.service = service;
    }

    // ============ GET (DTOs) ============
    // GET /api/profesores?nombre=ana&dominioCorreo=@uni.edu
    @GetMapping
    public List<ProfesorDTO> listar(
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String dominioCorreo) {
        return service.listarDTO(nombre, dominioCorreo);
    }

    // GET /api/profesores/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ProfesorDTO> obtenerPorId(@PathVariable String id) {
        return service.buscarDTOporId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ============ POST (Entidad) ============
    @PostMapping
    public ResponseEntity<Profesor> crear(@RequestBody Profesor profesor) {
        Profesor creado = service.crear(profesor);
        return ResponseEntity.created(URI.create("/api/profesores/" + creado.getCodProfesor()))
                .body(creado);
    }

    // ============ PUT (Entidad) ============
    @PutMapping("/{id}")
    public ResponseEntity<Profesor> actualizar(@PathVariable String id, @RequestBody Profesor profesor) {
        return service.actualizar(id, profesor)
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
