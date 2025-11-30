package com.upc.saludplusnuevo.Dtos;

import java.time.LocalDate;

public class HistoriaClinicaDTO {
    private int idHistoria;
    private LocalDate fechaCreacion;
    private String alergias;
    private String antecedentes;
    private String enfermedadesCronicas;
    private String detalle;
    private String diagnostico;
    private String tratamientos;


    private int idUsuario;
    private int idExamen;
    private int idMedicamento;

    public HistoriaClinicaDTO() {
    }


    public HistoriaClinicaDTO(int idHistoria, LocalDate fechaCreacion, String alergias, String antecedentes, String enfermedadesCronicas, String detalle, String diagnostico, String tratamientos, int idUsuario, int idExamen, int idMedicamento) {
        this.idHistoria = idHistoria;
        this.fechaCreacion = fechaCreacion;
        this.alergias = alergias;
        this.antecedentes = antecedentes;
        this.enfermedadesCronicas = enfermedadesCronicas;
        this.detalle = detalle;
        this.diagnostico = diagnostico;
        this.tratamientos = tratamientos;
        this.idUsuario = idUsuario;
        this.idExamen = idExamen;
        this.idMedicamento = idMedicamento;
    }


    public int getIdHistoria() {
        return idHistoria;
    }

    public void setIdHistoria(int idHistoria) {
        this.idHistoria = idHistoria;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getAlergias() {
        return alergias;
    }

    public void setAlergias(String alergias) {
        this.alergias = alergias;
    }

    public String getAntecedentes() {
        return antecedentes;
    }

    public void setAntecedentes(String antecedentes) {
        this.antecedentes = antecedentes;
    }

    public String getEnfermedadesCronicas() {
        return enfermedadesCronicas;
    }

    public void setEnfermedadesCronicas(String enfermedadesCronicas) {
        this.enfermedadesCronicas = enfermedadesCronicas;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamientos() {
        return tratamientos;
    }

    public void setTratamientos(String tratamientos) {
        this.tratamientos = tratamientos;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdExamen() {
        return idExamen;
    }

    public void setIdExamen(int idExamen) {
        this.idExamen = idExamen;
    }

    public int getIdMedicamento() {
        return idMedicamento;
    }

    public void setIdMedicamento(int idMedicamento) {
        this.idMedicamento = idMedicamento;
    }
}
