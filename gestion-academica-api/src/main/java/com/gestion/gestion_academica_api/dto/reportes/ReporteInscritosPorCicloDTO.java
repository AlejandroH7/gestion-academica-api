package com.gestion.gestion_academica_api.dto.reportes;

public class ReporteInscritosPorCicloDTO {
    private final String ciclo;
    private final Long totalEstudiantes;

    public ReporteInscritosPorCicloDTO(String ciclo, Long totalEstudiantes) {
        this.ciclo = ciclo;
        this.totalEstudiantes = totalEstudiantes;
    }

    public String getCiclo() { return ciclo; }
    public Long getTotalEstudiantes() { return totalEstudiantes; }
}
