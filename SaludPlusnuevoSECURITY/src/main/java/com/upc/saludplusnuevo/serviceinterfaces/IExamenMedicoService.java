package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Dtos.ExamenMedicoDTO;
import com.upc.saludplusnuevo.Entities.ExamenMedico;
import java.util.List;

public interface IExamenMedicoService {

    public List<ExamenMedico> list();
    // Métodos que usan la Entidad
    public void insert(ExamenMedico examenMedico);
    public void delete(int idExamenMedico);
    public ExamenMedico listId(int idExamenMedico);

    // Métodos que devuelven List<String[]> (nuevo estilo)
    public List<String[]> findByCitaMedicaIdCita(int idCita); // Modificado
    public List<String[]> findByTipoExamenConteniendo(String tipo); // Modificado
    // public List<String[]> list(); // (Opcional)
}