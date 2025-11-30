package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;
import java.util.Set;

@Entity
@Table(name = "medicamentos")
public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMedicamento;

    @Column(name = "nombre", length = 100)
    private String nombre;

    @Column(name = "dosis", length = 50)
    private String dosis;

    @Column(name = "frecuencia", length = 50)
    private String frecuencia;

    @Column(name = "duracion", length = 50)
    private String duracion;


    @ManyToOne
    @JoinColumn(name = "id_cita", nullable = false)
    private CitaMedica citaMedica;

    @OneToMany(mappedBy = "medicamento", cascade = CascadeType.ALL)
    private Set<HistoriaClinica> historiasClinicas;


    public Medicamento() {
    }

    public Medicamento(int idMedicamento, String nombre, String dosis, String frecuencia, String duracion, CitaMedica citaMedica, Set<HistoriaClinica> historiasClinicas) {
        this.idMedicamento = idMedicamento;
        this.nombre = nombre;
        this.dosis = dosis;
        this.frecuencia = frecuencia;
        this.duracion = duracion;
        this.citaMedica = citaMedica;
        this.historiasClinicas = historiasClinicas;
    }

    public int getIdMedicamento() {
        return idMedicamento;
    }

    public void setIdMedicamento(int idMedicamento) {
        this.idMedicamento = idMedicamento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public CitaMedica getCitaMedica() {
        return citaMedica;
    }

    public void setCitaMedica(CitaMedica citaMedica) {
        this.citaMedica = citaMedica;
    }

    public Set<HistoriaClinica> getHistoriasClinicas() {
        return historiasClinicas;
    }

    public void setHistoriasClinicas(Set<HistoriaClinica> historiasClinicas) {
        this.historiasClinicas = historiasClinicas;
    }
}
