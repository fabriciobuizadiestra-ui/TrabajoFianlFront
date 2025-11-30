package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.CitaMedica;
import com.upc.saludplusnuevo.Entities.HistoriaClinica;
import java.util.List;

public interface IHistoriaClinicaService {

    public List<HistoriaClinica> list();
    // Métodos que usan la Entidad
    public void insert(HistoriaClinica historiaClinica);
    public void delete(int idHistoriaClinica);
    public HistoriaClinica listId(int idHistoriaClinica);

    // Métodos que devuelven List<String[]> (nuevo estilo)
    public List<String[]> findByUsuarioIdUsuario(int idUsuario); // Modificado
    public List<String[]> findByEnfermedadCronica(String enfermedad); // Modificado
    public List<String[]> findByAlergia(String alergia); // Modificado
}