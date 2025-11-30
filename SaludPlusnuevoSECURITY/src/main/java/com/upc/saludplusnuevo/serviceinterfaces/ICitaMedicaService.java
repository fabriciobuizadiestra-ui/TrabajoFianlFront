package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.CitaMedica;
import java.time.LocalDate;
import java.util.List;

public interface ICitaMedicaService {

    // Métodos que usan la Entidad
    public void insert(CitaMedica citaMedica);
    public void delete(int idCitaMedica);
    public CitaMedica listId(int idCitaMedica);

    public List<CitaMedica> list();

    // Los demás los puedes dejar como String[] si los usas así en otros lados...
    public List<String[]> findByUsuarioIdUsuario(int idUsuario);
    public List<String[]> findByEstado(String estado);
    public List<String[]> findCitasPorUsuarioYFechas(int idUsuario, LocalDate fechaInicio, LocalDate fechaFin);
    public List<String[]> contarCitasPendientesPorUsuario(int idUsuario);
}