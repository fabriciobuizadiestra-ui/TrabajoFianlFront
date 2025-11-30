package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.EventoPeligroso;
import com.upc.saludplusnuevo.Repositories.IEventoPeligrosoRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IEventoPeligrosoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoPeligrosoServiceImplement implements IEventoPeligrosoService {

    @Autowired
    private IEventoPeligrosoRepository epR;

    // ... (métodos insert, delete, listId) ...
    @Override
    public void insert(EventoPeligroso eventoPeligroso) { epR.save(eventoPeligroso); }
    @Override
    public void delete(int idEventoPeligroso) { epR.deleteById(idEventoPeligroso); }
    @Override
    public EventoPeligroso listId(int idEventoPeligroso) { return epR.findById(idEventoPeligroso).orElse(new EventoPeligroso()); }


    // --- ¡ASEGÚRATE DE QUE ESTE MÉTODO ESTÉ ASÍ! ---
    @Override
    public List<String[]> list() {
        return epR.list();
    }
    // --- FIN DE LA CORRECCIÓN ---

    @Override
    public List<String[]> findByEstado(String estado) {
        return epR.findByEstado(estado);
    }

    @Override
    public List<String[]> findBySeveridad(String severidad) {
        return epR.findBySeveridad(severidad);
    }

    @Override
    public List<String[]> findEventosActivosPorSeveridad(String severidad) {
        return epR.findEventosActivosPorSeveridad(severidad);
    }
}
