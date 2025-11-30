package com.upc.saludplusnuevo.Entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Table(name = "examenes_medicos")
public class ExamenMedico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idExamen;

    @Column(name = "tipo_examen", length = 100)
    private String tipoExamen;

    @Column(name = "fecha")
    private LocalDate fecha;

    @Column(name = "resultado", length = 1000)
    private String resultado;

    @Column(name = "archivo_url", length = 255)
    private String archivoUrl;

    @ManyToOne
    @JoinColumn(name = "id_cita", nullable = false)
    private CitaMedica citaMedica;

    @OneToMany(mappedBy = "examenMedico", cascade = CascadeType.ALL)
    private Set<HistoriaClinica> historiasClinicas;


    public ExamenMedico() {
    }

    public ExamenMedico(int idExamen, String tipoExamen, LocalDate fecha, String resultado, String archivoUrl, CitaMedica citaMedica, Set<HistoriaClinica> historiasClinicas) {
        this.idExamen = idExamen;
        this.tipoExamen = tipoExamen;
        this.fecha = fecha;
        this.resultado = resultado;
        this.archivoUrl = archivoUrl;
        this.citaMedica = citaMedica;
        this.historiasClinicas = historiasClinicas;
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

    public CitaMedica getCitaMedica() {
        return citaMedica;
    }

    public void setCitaMedica(CitaMedica citaMedica) {
        this.citaMedica = citaMedica;
    }

    public Set<HistoriaClinica> getHistoriasClinicas() {
        return historiasClinicas;
    }

    public void setHistoriasClinicas(Set<HistoriaClinica> historiasClinicas) {
        this.historiasClinicas = historiasClinicas;
    }
}