package com.gestion.gestion_academica_api.domain.repository;

import com.gestion.gestion_academica_api.domain.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, String> {
    List<Curso> findByNombreIgnoreCaseContaining(String nombre);
    List<Curso> findByCreditos(Short creditos);
}
