package com.upc.saludplusnuevo.Dtos;

public class CitaPresencialDTO {

    private int idCita; // La PK/FK
    private String direccion;
    private String consultorio;
    private String piso;
    private String latitud;
    private String longitud;
    private boolean requiereAmbulancia;


    public CitaPresencialDTO() {
    }

    public CitaPresencialDTO(int idCita, String direccion, String consultorio, String piso, String latitud, String longitud, boolean requiereAmbulancia) {
        this.idCita = idCita;
        this.direccion = direccion;
        this.consultorio = consultorio;
        this.piso = piso;
        this.latitud = latitud;
        this.longitud = longitud;
        this.requiereAmbulancia = requiereAmbulancia;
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
}
