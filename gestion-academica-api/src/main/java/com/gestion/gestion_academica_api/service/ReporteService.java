package com.gestion.gestion_academica_api.service;

import com.gestion.gestion_academica_api.domain.repository.InscripcionRepository;
import com.gestion.gestion_academica_api.dto.reportes.ReporteCursosPorProfesorDTO;
import com.gestion.gestion_academica_api.dto.reportes.ReporteInscritosPorCicloDTO;
import com.gestion.gestion_academica_api.dto.reportes.ReportePromedioPorCursoDTO;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReporteService {

    private final InscripcionRepository inscripcionRepository;

    public ReporteService(InscripcionRepository inscripcionRepository) {
        this.inscripcionRepository = inscripcionRepository;
    }

    public List<ReporteCursosPorProfesorDTO> cursosPorProfesor() {
        return inscripcionRepository.cursosPorProfesor();
    }

    public List<ReportePromedioPorCursoDTO> promedioPorCurso() {
        return inscripcionRepository.promedioPorCurso();
    }

    public List<ReporteInscritosPorCicloDTO> inscritosPorCiclo() {
        return inscripcionRepository.inscritosPorCiclo();
    }

    public List<ReportePromedioPorCursoDTO> topCursosPorPromedio(int limite) {
        return inscripcionRepository.topCursosPorPromedio(PageRequest.of(0, Math.max(1, limite)));
    }
}
