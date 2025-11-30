package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "citas_presenciales")
public class CitaPresencial {

    @Id
    @Column(name = "id_cita") // NO es autogenerado
    private int idCita;

    @Column(name = "direccion", length = 200)
    private String direccion;

    @Column(name = "consultorio", length = 200)
    private String consultorio;

    @Column(name = "piso", length = 200)
    private String piso;

    @Column(name = "latitud", length = 200)
    private String latitud;

    @Column(name = "longitud", length = 200)
    private String longitud;

    @Column(name = "requiere_ambulancia")
    private boolean requiereAmbulancia;


    @OneToOne
    @MapsId
    @JoinColumn(name = "id_cita")
    private CitaMedica citaMedica;

    public CitaPresencial() {
    }

    public CitaPresencial(int idCita, String direccion, String consultorio, String piso, String latitud, String longitud, boolean requiereAmbulancia, CitaMedica citaMedica) {
        this.idCita = idCita;
        this.direccion = direccion;
        this.consultorio = consultorio;
        this.piso = piso;
        this.latitud = latitud;
        this.longitud = longitud;
        this.requiereAmbulancia = requiereAmbulancia;
        this.citaMedica = citaMedica;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;
    }

    public String getPiso() {
        return piso;
    }

    public void setPiso(String piso) {
        this.piso = piso;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public boolean isRequiereAmbulancia() {
        return requiereAmbulancia;
    }

    public void setRequiereAmbulancia(boolean requiereAmbulancia) {
        this.requiereAmbulancia = requiereAmbulancia;
    }

    public CitaMedica getCitaMedica() {
        return citaMedica;
    }

    public void setCitaMedica(CitaMedica citaMedica) {
        this.citaMedica = citaMedica;
    }
}

