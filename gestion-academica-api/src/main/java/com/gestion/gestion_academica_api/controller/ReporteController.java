package com.gestion.gestion_academica_api.controller;

import com.gestion.gestion_academica_api.dto.reportes.ReporteCursosPorProfesorDTO;
import com.gestion.gestion_academica_api.dto.reportes.ReporteInscritosPorCicloDTO;
import com.gestion.gestion_academica_api.dto.reportes.ReportePromedioPorCursoDTO;
import com.gestion.gestion_academica_api.service.ReporteService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/cursos-por-profesor")
    public List<ReporteCursosPorProfesorDTO> cursosPorProfesor() {
        return reporteService.cursosPorProfesor();
    }

    @GetMapping("/promedio-por-curso")
    public List<ReportePromedioPorCursoDTO> promedioPorCurso() {
        return reporteService.promedioPorCurso();
    }

    @GetMapping("/inscritos-por-ciclo")
    public List<ReporteInscritosPorCicloDTO> inscritosPorCiclo() {
        return reporteService.inscritosPorCiclo();
    }

    @GetMapping("/top-cursos-promedio")
    public List<ReportePromedioPorCursoDTO> topCursosPorPromedio(@RequestParam(defaultValue = "3") int limite) {
        return reporteService.topCursosPorPromedio(limite);
    }
}
