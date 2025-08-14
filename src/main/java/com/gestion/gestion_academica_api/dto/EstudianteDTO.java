package com.gestion.gestion_academica_api.dto;

public class EstudianteDTO {
    private String carnet;
    private String nombreCompleto;
    private Integer edad; // derivado de la fecha de nacimiento

    public EstudianteDTO(String carnet, String nombreCompleto, Integer edad) {
        this.carnet = carnet;
        this.nombreCompleto = nombreCompleto;
        this.edad = edad;
    }

    public String getCarnet() { return carnet; }
    public String getNombreCompleto() { return nombreCompleto; }
    public Integer getEdad() { return edad; }
}
