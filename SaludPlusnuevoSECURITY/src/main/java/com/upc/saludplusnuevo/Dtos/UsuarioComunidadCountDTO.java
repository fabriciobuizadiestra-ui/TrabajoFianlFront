package com.upc.saludplusnuevo.Dtos;

public class UsuarioComunidadCountDTO {
    private int cantidadUsuarios;


    public UsuarioComunidadCountDTO() {
    }

    public UsuarioComunidadCountDTO(int cantidadUsuarios) {
        this.cantidadUsuarios = cantidadUsuarios;
    }

    public int getCantidadUsuarios() {
        return cantidadUsuarios;
    }

    public void setCantidadUsuarios(int cantidadUsuarios) {
        this.cantidadUsuarios = cantidadUsuarios;
    }
}
