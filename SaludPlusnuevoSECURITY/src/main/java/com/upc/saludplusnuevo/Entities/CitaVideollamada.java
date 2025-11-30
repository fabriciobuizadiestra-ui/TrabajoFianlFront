package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "citas_videollamadas")
public class CitaVideollamada {

    @Id
    @Column(name = "id_cita") // NO es autogenerado
    private int idCita;

    @Column(name = "plataforma", length = 50)
    private String plataforma;

    @Column(name = "enlace", length = 255)
    private String enlace;

    @Column(name = "codigo_acceso", length = 50)
    private String codigoAcceso;

    @Column(name = "zona_horaria", length = 50)
    private String zonaHoraria;

    @Column(name = "instrucciones", length = 200)
    private String instrucciones;


    @OneToOne
    @MapsId
    @JoinColumn(name = "id_cita")
    private CitaMedica citaMedica;


    public CitaVideollamada() {
    }

    public CitaVideollamada(int idCita, String plataforma, String enlace, String codigoAcceso, String zonaHoraria, String instrucciones, CitaMedica citaMedica) {
        this.idCita = idCita;
        this.plataforma = plataforma;
        this.enlace = enlace;
        this.codigoAcceso = codigoAcceso;
        this.zonaHoraria = zonaHoraria;
        this.instrucciones = instrucciones;
        this.citaMedica = citaMedica;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getEnlace() {
        return enlace;
    }

    public void setEnlace(String enlace) {
        this.enlace = enlace;
    }

    public String getCodigoAcceso() {
        return codigoAcceso;
    }

    public void setCodigoAcceso(String codigoAcceso) {
        this.codigoAcceso = codigoAcceso;
    }

    public String getZonaHoraria() {
        return zonaHoraria;
    }

    public void setZonaHoraria(String zonaHoraria) {
        this.zonaHoraria = zonaHoraria;
    }

    public String getInstrucciones() {
        return instrucciones;
    }

    public void setInstrucciones(String instrucciones) {
        this.instrucciones = instrucciones;
    }

    public CitaMedica getCitaMedica() {
        return citaMedica;
    }

    public void setCitaMedica(CitaMedica citaMedica) {
        this.citaMedica = citaMedica;
    }
}