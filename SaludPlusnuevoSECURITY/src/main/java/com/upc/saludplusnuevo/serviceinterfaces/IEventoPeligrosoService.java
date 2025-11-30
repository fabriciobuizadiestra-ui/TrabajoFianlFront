package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.EventoPeligroso;
import java.util.List;

public interface IEventoPeligrosoService {
    public void insert(EventoPeligroso eventoPeligroso);
    public void delete(int idEventoPeligroso);
    public EventoPeligroso listId(int idEventoPeligroso);
    public List<String[]> list(); // Cambia List<EventoPeligroso> por List<String[]>
    public List<String[]> findByEstado(String estado);
    public List<String[]> findBySeveridad(String severidad);
    public List<String[]> findEventosActivosPorSeveridad(String severidad);
}
