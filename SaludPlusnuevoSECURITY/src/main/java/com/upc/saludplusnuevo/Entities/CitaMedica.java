package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "citas_medicas")
public class CitaMedica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCita;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "hora", length = 100, nullable = false)
    private String hora;

    @Column(name = "tipo", length = 200)
    private String tipo;

    @Column(name = "estado", length = 200)
    private String estado;

    @Column(name = "motivo")
    private String motivo;

    @Column(name = "duracion_min")
    private int duracionMin;

    @Column(name = "creado_en")
    private LocalDate creadoEn;


    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @OneToMany(mappedBy = "citaMedica", cascade = CascadeType.ALL)
    private Set<ExamenMedico> examenes;

    @OneToMany(mappedBy = "citaMedica", cascade = CascadeType.ALL)
    private Set<Medicamento> medicamentos;


    @OneToOne(mappedBy = "citaMedica", cascade = CascadeType.ALL)
    private CitaPresencial citaPresencial;


    @OneToOne(mappedBy = "citaMedica", cascade = CascadeType.ALL)
    private CitaVideollamada citaVideollamada;


    public CitaMedica() {
    }

    public CitaMedica(int idCita, LocalDate fecha, String hora, String tipo, String estado, String motivo, int duracionMin, LocalDate creadoEn, Usuario usuario, Set<ExamenMedico> examenes, Set<Medicamento> medicamentos, CitaPresencial citaPresencial, CitaVideollamada citaVideollamada) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.hora = hora;
        this.tipo = tipo;
        this.estado = estado;
        this.motivo = motivo;
        this.duracionMin = duracionMin;
        this.creadoEn = creadoEn;
        this.usuario = usuario;
        this.examenes = examenes;
        this.medicamentos = medicamentos;
        this.citaPresencial = citaPresencial;
        this.citaVideollamada = citaVideollamada;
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

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Set<ExamenMedico> getExamenes() {
        return examenes;
    }

    public void setExamenes(Set<ExamenMedico> examenes) {
        this.examenes = examenes;
    }

    public Set<Medicamento> getMedicamentos() {
        return medicamentos;
    }

    public void setMedicamentos(Set<Medicamento> medicamentos) {
        this.medicamentos = medicamentos;
    }

    public CitaPresencial getCitaPresencial() {
        return citaPresencial;
    }

    public void setCitaPresencial(CitaPresencial citaPresencial) {
        this.citaPresencial = citaPresencial;
    }

    public CitaVideollamada getCitaVideollamada() {
        return citaVideollamada;
    }

    public void setCitaVideollamada(CitaVideollamada citaVideollamada) {
        this.citaVideollamada = citaVideollamada;
    }
}