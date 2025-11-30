package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "eventos_peligrosos")
public class EventoPeligroso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idEvento;

    @Column(name = "tipo", length = 100)
    private String tipo;

    @Column(name = "descripcion", length = 1000)
    private String descripcion;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "ubicacion", length = 100)
    private String ubicacion;

    @Column(name = "latitud", length = 200)
    private String latitud;

    @Column(name = "longitud", length = 200)
    private String longitud;

    @Column(name = "severidad", length = 200)
    private String severidad;

    @Column(name = "estado", length = 200)
    private String estado;


    public EventoPeligroso() {
    }

    public EventoPeligroso(int idEvento, String tipo, String descripcion, LocalDate fecha, String ubicacion, String latitud, String longitud, String severidad, String estado) {
        this.idEvento = idEvento;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.ubicacion = ubicacion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.severidad = severidad;
        this.estado = estado;
    }

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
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

    public String getSeveridad() {
        return severidad;
    }

    public void setSeveridad(String severidad) {
        this.severidad = severidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
