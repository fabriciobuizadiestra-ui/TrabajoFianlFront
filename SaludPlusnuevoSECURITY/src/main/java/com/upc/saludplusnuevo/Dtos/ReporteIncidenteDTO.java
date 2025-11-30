package com.upc.saludplusnuevo.Dtos;

import java.time.LocalDate;

public class ReporteIncidenteDTO {
    private int idReporte;
    private String tipoIncidente;
    private String descripcion;
    private LocalDate fecha;
    private String hora;
    private String lugarIncidente;


    public ReporteIncidenteDTO() {
    }

    public ReporteIncidenteDTO(int idReporte, String tipoIncidente, String descripcion, LocalDate fecha, String hora, String lugarIncidente) {
        this.idReporte = idReporte;
        this.tipoIncidente = tipoIncidente;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.hora = hora;
        this.lugarIncidente = lugarIncidente;
    }


    public int getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(int idReporte) {
        this.idReporte = idReporte;
    }

    public String getTipoIncidente() {
        return tipoIncidente;
    }

    public void setTipoIncidente(String tipoIncidente) {
        this.tipoIncidente = tipoIncidente;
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

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getLugarIncidente() {
        return lugarIncidente;
    }

    public void setLugarIncidente(String lugarIncidente) {
        this.lugarIncidente = lugarIncidente;
    }
}