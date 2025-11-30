package com.upc.saludplusnuevo.Dtos;

import java.time.LocalDate;

public class GeolocalizacionDTO {
    private int idGeolocalizacion;
    private String latitud;
    private String longitud;
    private LocalDate fecha;
    private int idUsuario;

    public GeolocalizacionDTO() {
    }

    public GeolocalizacionDTO(int idGeolocalizacion, String latitud, String longitud, LocalDate fecha, int idUsuario) {
        this.idGeolocalizacion = idGeolocalizacion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.fecha = fecha;
        this.idUsuario = idUsuario;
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

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
}
