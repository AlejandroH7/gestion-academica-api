package com.gestion.gestion_academica_api.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "profesor")
public class Profesor {

    @Id
    @Column(name = "cod_profesor", length = 20, nullable = false)
    private String codProfesor;

    @Column(name = "nombre_completo", length = 100, nullable = false)
    private String nombreCompleto;

    @Column(name = "correo", length = 120, nullable = false, unique = true)
    private String correo;

    // Getters y Setters
    public String getCodProfesor() { return codProfesor; }
    public void setCodProfesor(String codProfesor) { this.codProfesor = codProfesor; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
