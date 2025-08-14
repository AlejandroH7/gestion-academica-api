package com.gestion.gestion_academica_api.dto;

public class ProfesorDTO {
    private String codProfesor;
    private String nombreCompleto;
    private String correo;

    public ProfesorDTO(String codProfesor, String nombreCompleto, String correo) {
        this.codProfesor = codProfesor;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
    }

    public String getCodProfesor() { return codProfesor; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreo() { return correo; }
}
