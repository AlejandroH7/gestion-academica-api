package com.gestion.gestion_academica_api.domain.repository;

import com.gestion.gestion_academica_api.domain.model.Inscripcion;
import com.gestion.gestion_academica_api.dto.reportes.ReporteCursosPorProfesorDTO;
import com.gestion.gestion_academica_api.dto.reportes.ReporteInscritosPorCicloDTO;
import com.gestion.gestion_academica_api.dto.reportes.ReportePromedioPorCursoDTO;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    @Query("""
        SELECT NEW com.gestion.gestion_academica_api.dto.reportes.ReporteCursosPorProfesorDTO(
            COALESCE(i.profesor.nombreCompleto, 'SIN PROFESOR'),
            COUNT(DISTINCT i.curso.codCurso)
        )
        FROM Inscripcion i
        GROUP BY i.profesor.nombreCompleto
        ORDER BY COUNT(DISTINCT i.curso.codCurso) DESC
    """ )
    List<ReporteCursosPorProfesorDTO> cursosPorProfesor();

    @Query("""
        SELECT NEW com.gestion.gestion_academica_api.dto.reportes.ReportePromedioPorCursoDTO(
            i.curso.nombre,
            AVG(i.notaFinal)
        )
        FROM Inscripcion i
        GROUP BY i.curso.nombre
        ORDER BY AVG(i.notaFinal) DESC
    """ )
    List<ReportePromedioPorCursoDTO> promedioPorCurso();

    @Query("""
        SELECT NEW com.gestion.gestion_academica_api.dto.reportes.ReporteInscritosPorCicloDTO(
            i.ciclo,
            COUNT(DISTINCT i.estudiante.carnet)
        )
        FROM Inscripcion i
        GROUP BY i.ciclo
        ORDER BY i.ciclo ASC
    """ )
    List<ReporteInscritosPorCicloDTO> inscritosPorCiclo();

    @Query("""
        SELECT NEW com.gestion.gestion_academica_api.dto.reportes.ReportePromedioPorCursoDTO(
            i.curso.nombre,
            AVG(i.notaFinal)
        )
        FROM Inscripcion i
        GROUP BY i.curso.nombre
        ORDER BY AVG(i.notaFinal) DESC
    """ )
    List<ReportePromedioPorCursoDTO> topCursosPorPromedio(Pageable pageable);
}
