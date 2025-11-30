package com.upc.saludplusnuevo.Dtos;

import java.time.LocalDate;

public class EventoPeligrosoDTO {
    private int idEvento;
    private String tipo;
    private String descripcion;
    private LocalDate fecha;
    private String ubicacion;
    private String latitud;
    private String longitud;
    private String severidad;
    private String estado;


    public EventoPeligrosoDTO() {
    }

    public EventoPeligrosoDTO(int idEvento, String tipo, String descripcion, LocalDate fecha, String ubicacion, String latitud, String longitud, String severidad, String estado) {
        this.idEvento = idEvento;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.ubicacion = ubicacion;
        this.latitud = latitud;
        this.longitud = longitud;
        this.severidad = severidad;
        this.estado = estado;
    }


    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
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

    public String getSeveridad() {
        return severidad;
    }

    public void setSeveridad(String severidad) {
        this.severidad = severidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public static class CitaVideollamadaDTO {

        private int idCita; // La PK/FK
        private String plataforma;
        private String enlace;
        private String codigoAcceso;
        private String zonaHoraria;
        private String instrucciones;

        public CitaVideollamadaDTO() {
        }

        public CitaVideollamadaDTO(int idCita, String plataforma, String enlace, String codigoAcceso, String zonaHoraria, String instrucciones) {
            this.idCita = idCita;
            this.plataforma = plataforma;
            this.enlace = enlace;
            this.codigoAcceso = codigoAcceso;
            this.zonaHoraria = zonaHoraria;
            this.instrucciones = instrucciones;
        }


        public int getIdCita() {
            return idCita;
        }

        public void setIdCita(int idCita) {
            this.idCita = idCita;
        }

        public String getPlataforma() {
            return plataforma;
        }

        public void setPlataforma(String plataforma) {
            this.plataforma = plataforma;
        }

        public String getEnlace() {
            return enlace;
        }

        public void setEnlace(String enlace) {
            this.enlace = enlace;
        }

        public String getCodigoAcceso() {
            return codigoAcceso;
        }

        public void setCodigoAcceso(String codigoAcceso) {
            this.codigoAcceso = codigoAcceso;
        }

        public String getZonaHoraria() {
            return zonaHoraria;
        }

        public void setZonaHoraria(String zonaHoraria) {
            this.zonaHoraria = zonaHoraria;
        }

        public String getInstrucciones() {
            return instrucciones;
        }

        public void setInstrucciones(String instrucciones) {
            this.instrucciones = instrucciones;
        }
    }
}
