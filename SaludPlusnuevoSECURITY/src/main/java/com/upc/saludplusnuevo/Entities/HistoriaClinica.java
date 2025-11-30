package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "historias_clinicas")
public class HistoriaClinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idHistoria;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    @Column(name = "alergias", length = 1000)
    private String alergias;

    @Column(name = "antecedentes", length = 1000)
    private String antecedentes;

    @Column(name = "enfermedades_cronicas", length = 1000)
    private String enfermedadesCronicas;

    @Column(name = "detalle", length = 250)
    private String detalle;

    @Column(name = "diagnostico", length = 250)
    private String diagnostico;

    @Column(name = "tratamientos", length = 250)
    private String tratamientos;


    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_examen")
    private ExamenMedico examenMedico;

    @ManyToOne
    @JoinColumn(name = "id_medicamento")
    private Medicamento medicamento;


    public HistoriaClinica() {
    }

    public HistoriaClinica(int idHistoria, LocalDate fechaCreacion, String alergias, String antecedentes, String enfermedadesCronicas, String detalle, String diagnostico, String tratamientos, Usuario usuario, ExamenMedico examenMedico, Medicamento medicamento) {
        this.idHistoria = idHistoria;
        this.fechaCreacion = fechaCreacion;
        this.alergias = alergias;
        this.antecedentes = antecedentes;
        this.enfermedadesCronicas = enfermedadesCronicas;
        this.detalle = detalle;
        this.diagnostico = diagnostico;
        this.tratamientos = tratamientos;
        this.usuario = usuario;
        this.examenMedico = examenMedico;
        this.medicamento = medicamento;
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

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public ExamenMedico getExamenMedico() {
        return examenMedico;
    }

    public void setExamenMedico(ExamenMedico examenMedico) {
        this.examenMedico = examenMedico;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }
}
