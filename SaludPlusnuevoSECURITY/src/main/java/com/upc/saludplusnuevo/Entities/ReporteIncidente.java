package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reportes_incidentes")
public class ReporteIncidente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idReporte;

    @Column(name = "tipo_incidente", length = 100)
    private String tipoIncidente;

    @Column(name = "descripcion", length = 1000)
    private String descripcion;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "hora", length = 10)
    private String hora;

    @Column(name = "lugar_incidente", length = 250)
    private String lugarIncidente;


    public ReporteIncidente() {
    }

    public ReporteIncidente(int idReporte, String tipoIncidente, String descripcion, LocalDate fecha, String hora, String lugarIncidente) {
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
