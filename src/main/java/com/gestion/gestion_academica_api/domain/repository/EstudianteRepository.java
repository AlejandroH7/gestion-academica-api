package com.gestion.gestion_academica_api.domain.repository;

import com.gestion.gestion_academica_api.domain.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EstudianteRepository extends JpaRepository<Estudiante, String> {
    List<Estudiante> findByApellidoIgnoreCaseContaining(String apellido);
    List<Estudiante> findByNombreIgnoreCaseContaining(String nombre);
}
