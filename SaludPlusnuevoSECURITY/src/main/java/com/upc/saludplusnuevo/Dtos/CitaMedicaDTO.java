package com.upc.saludplusnuevo.Dtos;

import java.time.LocalDate;

public class CitaMedicaDTO {
    private int idCita;
    private LocalDate fecha;
    private String hora;
    private String tipo;
    private String estado;
    private String motivo;
    private int duracionMin;
    private LocalDate creadoEn;
    private int idUsuario;

    public CitaMedicaDTO() {
    }

    public CitaMedicaDTO(int idCita, LocalDate fecha, String hora, String tipo, String estado, String motivo, int duracionMin, LocalDate creadoEn, int idUsuario) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.hora = hora;
        this.tipo = tipo;
        this.estado = estado;
        this.motivo = motivo;
        this.duracionMin = duracionMin;
        this.creadoEn = creadoEn;
        this.idUsuario = idUsuario;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getDuracionMin() {
        return duracionMin;
    }

    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }

    public LocalDate getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(LocalDate creadoEn) {
        this.creadoEn = creadoEn;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
}
