package com.gestion.gestion_academica_api.domain.repository;

import com.gestion.gestion_academica_api.domain.model.Profesor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProfesorRepository extends JpaRepository<Profesor, String> {
    List<Profesor> findByNombreCompletoIgnoreCaseContaining(String nombre);
    List<Profesor> findByCorreoEndingWith(String dominio); // ej: "@uni.edu"
}
