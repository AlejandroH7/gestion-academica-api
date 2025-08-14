package com.gestion.gestion_academica_api.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "curso")
public class Curso {

    @Id
    @Column(name = "cod_curso", length = 20, nullable = false)
    private String codCurso;

    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;

    // SMALLINT en BD -> Short en Java
    @Column(name = "creditos", nullable = false)
    private Short creditos;

    // FK opcional (lo manejamos como String para CRUD simple)
    @Column(name = "cod_prerequisito", length = 20)
    private String codPrerequisito;

    // Getters y Setters
    public String getCodCurso() { return codCurso; }
    public void setCodCurso(String codCurso) { this.codCurso = codCurso; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Short getCreditos() { return creditos; }
    public void setCreditos(Short creditos) { this.creditos = creditos; }

    public String getCodPrerequisito() { return codPrerequisito; }
    public void setCodPrerequisito(String codPrerequisito) { this.codPrerequisito = codPrerequisito; }
}
