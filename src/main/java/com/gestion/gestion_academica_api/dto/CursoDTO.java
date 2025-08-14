package com.gestion.gestion_academica_api.dto;

public class CursoDTO {
    private String codCurso;
    private String nombre;
    private Short creditos;
    private boolean tienePrerequisito; // derivado
    private String codPrerequisito;    // opcional, por transparencia

    public CursoDTO(String codCurso, String nombre, Short creditos, String codPrerequisito) {
        this.codCurso = codCurso;
        this.nombre = nombre;
        this.creditos = creditos;
        this.codPrerequisito = codPrerequisito;
        this.tienePrerequisito = (codPrerequisito != null && !codPrerequisito.isBlank());
    }

    public String getCodCurso() { return codCurso; }
    public String getNombre() { return nombre; }
    public Short getCreditos() { return creditos; }
    public boolean isTienePrerequisito() { return tienePrerequisito; }
    public String getCodPrerequisito() { return codPrerequisito; }
}
