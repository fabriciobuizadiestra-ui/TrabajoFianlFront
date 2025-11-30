package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.CitaPresencial;
import java.util.List;

public interface ICitaPresencialService {

    // Métodos que usan la Entidad
    public void insert(CitaPresencial citaPresencial);
    public void delete(int idCitaPresencial);
    public CitaPresencial listId(int idCitaPresencial);
    public List<CitaPresencial> list();
    // Métodos que devuelven List<String[]> (nuevo estilo)
    public List<String[]> findCitasConAmbulancia(); // Modificado
    public List<String[]> findByPiso(String piso); // Modificado
    // public List<String[]> list(); // (Opcional si necesitas un listado completo)
    public List<CitaPresencial> buscarPorConsultorio(String consultorio);
}
