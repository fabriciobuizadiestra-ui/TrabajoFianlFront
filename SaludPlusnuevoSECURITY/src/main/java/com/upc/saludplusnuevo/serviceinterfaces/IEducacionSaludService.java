package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.EducacionSalud;
import java.util.List;

public interface IEducacionSaludService {

    public void insert(EducacionSalud educacionSalud);
    public void delete(int idEducacionSalud);
    public EducacionSalud listId(int idEducacionSalud);
    public List<String[]> list(); // Cambia List<EducacionSalud> por List<String[]>
    public List<String[]> findByTipo(String tipo);
    public List<String[]> findByTituloConteniendo(String palabraClave);
}