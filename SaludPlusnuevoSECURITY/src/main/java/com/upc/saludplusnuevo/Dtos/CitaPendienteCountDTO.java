package com.upc.saludplusnuevo.Dtos;

public class CitaPendienteCountDTO {
    private int cantidadCitasPendientes;

    public CitaPendienteCountDTO() {
    }

    public CitaPendienteCountDTO(int cantidadCitasPendientes) {
        this.cantidadCitasPendientes = cantidadCitasPendientes;
    }

    public int getCantidadCitasPendientes() {
        return cantidadCitasPendientes;
    }

    public void setCantidadCitasPendientes(int cantidadCitasPendientes) {
        this.cantidadCitasPendientes = cantidadCitasPendientes;
    }
}
