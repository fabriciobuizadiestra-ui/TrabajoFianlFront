package com.upc.saludplusnuevo.Dtos;

import java.time.LocalDate;

public class ExamenMedicoDTO {
    private int idExamen;
    private String tipoExamen;
    private LocalDate fecha;
    private String resultado;
    private String archivoUrl;
    private int idCita;


    public ExamenMedicoDTO() {
    }

    public ExamenMedicoDTO(int idExamen, String tipoExamen, LocalDate fecha, String resultado, String archivoUrl, int idCita) {
        this.idExamen = idExamen;
        this.tipoExamen = tipoExamen;
        this.fecha = fecha;
        this.resultado = resultado;
        this.archivoUrl = archivoUrl;
        this.idCita = idCita;
    }

    public int getIdExamen() {
        return idExamen;
    }

    public void setIdExamen(int idExamen) {
        this.idExamen = idExamen;
    }

    public String getTipoExamen() {
        return tipoExamen;
    }

    public void setTipoExamen(String tipoExamen) {
        this.tipoExamen = tipoExamen;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getArchivoUrl() {
        return archivoUrl;
    }

    public void setArchivoUrl(String archivoUrl) {
        this.archivoUrl = archivoUrl;
    }

    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }
}