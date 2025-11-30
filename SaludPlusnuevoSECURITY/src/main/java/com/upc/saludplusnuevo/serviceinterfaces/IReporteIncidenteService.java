package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.ReporteIncidente;
import java.time.LocalDate;
import java.util.List;

public interface IReporteIncidenteService {

    public void insert(ReporteIncidente reporteIncidente);
    public void delete(int idReporteIncidente);
    public ReporteIncidente listId(int idReporteIncidente);
    public List<ReporteIncidente> list(); // Cambia List<ReporteIncidente> por List<String[]>
    public List<String[]> findByTipoIncidente(String tipoIncidente);
    public List<String[]> findIncidentesEntreFechas(LocalDate fechaInicio, LocalDate fechaFin);
}
