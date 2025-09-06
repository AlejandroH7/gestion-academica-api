package com.gestion.gestion_academica_api.domain.model;

import jakarta.persistence.*;

@Entity
@Table(name = "inscripcion")
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_inscripcion")
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "carnet", referencedColumnName = "carnet")
    private Estudiante estudiante;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "cod_curso", referencedColumnName = "cod_curso")
    private Curso curso;

    @ManyToOne(optional = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "cod_profesor", referencedColumnName = "cod_profesor")
    private Profesor profesor;

    @Column(name = "ciclo", length = 20, nullable = false)
    private String ciclo;

    @Column(name = "nota_final")
    private Double notaFinal;

    public Long getId() { return id; }
    public Estudiante getEstudiante() { return estudiante; }
    public Curso getCurso() { return curso; }
    public Profesor getProfesor() { return profesor; }
    public String getCiclo() { return ciclo; }
    public Double getNotaFinal() { return notaFinal; }

    public void setId(Long id) { this.id = id; }
    public void setEstudiante(Estudiante estudiante) { this.estudiante = estudiante; }
    public void setCurso(Curso curso) { this.curso = curso; }
    public void setProfesor(Profesor profesor) { this.profesor = profesor; }
    public void setCiclo(String ciclo) { this.ciclo = ciclo; }
    public void setNotaFinal(Double notaFinal) { this.notaFinal = notaFinal; }
}
