package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.CitaVideollamada;
import java.util.List;

public interface ICitaVideollamadaService {

    // Métodos que usan la Entidad
    public void insert(CitaVideollamada citaVideollamada);
    public void delete(int idCitaVideollamada);
    public CitaVideollamada listId(int idCitaVideollamada);

    // Métodos que devuelven List<String[]> (nuevo estilo)
    public List<String[]> findByPlataforma(String plataforma); // Modificado
}
