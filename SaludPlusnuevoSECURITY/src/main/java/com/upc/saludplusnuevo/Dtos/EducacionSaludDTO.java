package com.upc.saludplusnuevo.Dtos;

import java.time.LocalDate;

public class EducacionSaludDTO {
    private int idEdu;
    private String tipo;
    private String titulo;
    private String descripcion;
    private LocalDate fechaPublicacion;
    private int idOrganizacion;


    public EducacionSaludDTO() {
    }


    public EducacionSaludDTO(int idEdu, String tipo, String titulo, String descripcion, LocalDate fechaPublicacion, int idOrganizacion) {
        this.idEdu = idEdu;
        this.tipo = tipo;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.fechaPublicacion = fechaPublicacion;
        this.idOrganizacion = idOrganizacion;
    }

    public int getIdEdu() {
        return idEdu;
    }

    public void setIdEdu(int idEdu) {
        this.idEdu = idEdu;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDate fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public int getIdOrganizacion() {
        return idOrganizacion;
    }

    public void setIdOrganizacion(int idOrganizacion) {
        this.idOrganizacion = idOrganizacion;
    }
}
