package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "geolocalizacion")
public class Geolocalizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idGeolocalizacion;

    @Column(name = "latitud", length = 20)
    private String latitud;

    @Column(name = "longitud", length = 20)
    private String longitud;

    @Column(name = "fecha")
    private LocalDate fecha;


    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;


    public Geolocalizacion() {
    }

    public Geolocalizacion(int idGeolocalizacion, String latitud, String longitud, LocalDate fecha, Usuario usuario) {
        this.idGeolocalizacion = idGeolocalizacion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.fecha = fecha;
        this.usuario = usuario;
    }

    public int getIdGeolocalizacion() {
        return idGeolocalizacion;
    }

    public void setIdGeolocalizacion(int idGeolocalizacion) {
        this.idGeolocalizacion = idGeolocalizacion;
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

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}

