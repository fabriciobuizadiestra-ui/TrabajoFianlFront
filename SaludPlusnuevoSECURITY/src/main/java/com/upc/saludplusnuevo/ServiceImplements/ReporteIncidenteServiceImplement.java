package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.ReporteIncidente;
import com.upc.saludplusnuevo.Repositories.IReporteIncidenteRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IReporteIncidenteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReporteIncidenteServiceImplement implements IReporteIncidenteService {

    @Autowired
    private IReporteIncidenteRepository riR;

    // ... (métodos insert, delete, listId) ...
    @Override
    public void insert(ReporteIncidente reporteIncidente) { riR.save(reporteIncidente); }
    @Override
    public void delete(int idReporteIncidente) { riR.deleteById(idReporteIncidente); }
    @Override
    public ReporteIncidente listId(int idReporteIncidente) { return riR.findById(idReporteIncidente).orElse(new ReporteIncidente()); }

    @Override
    public List<ReporteIncidente> list() {
        return riR.findAll();
    }


    // --- ¡ASEGÚRATE DE QUE ESTE MÉTODO ESTÉ ASÍ! ---

    // --- FIN DE LA CORRECCIÓN ---

    @Override
    public List<String[]> findByTipoIncidente(String tipoIncidente) {
        return riR.findByTipoIncidente(tipoIncidente);
    }

    @Override
    public List<String[]> findIncidentesEntreFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        return riR.findIncidentesEntreFechas(fechaInicio, fechaFin);
    }
}