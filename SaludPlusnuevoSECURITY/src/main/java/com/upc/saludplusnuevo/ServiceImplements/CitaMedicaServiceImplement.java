package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.CitaMedica;
import com.upc.saludplusnuevo.Repositories.ICitaMedicaRepository;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class CitaMedicaServiceImplement implements ICitaMedicaService {

    @Autowired
    private ICitaMedicaRepository cmR;

    @Override
    public void insert(CitaMedica citaMedica) {
        cmR.save(citaMedica);
    }

    @Override
    public void delete(int idCitaMedica) {
        cmR.deleteById(idCitaMedica);
    }

    @Override
    public CitaMedica listId(int idCitaMedica) {
        return cmR.findById(idCitaMedica).orElse(new CitaMedica());
    }

    // --- Métodos de listado (Nuevo Estilo) ---
    @Override
    public List<CitaMedica> list() {
        return cmR.findAll();
    }

    @Override
    public List<String[]> findByUsuarioIdUsuario(int idUsuario) {
        return cmR.findByUsuarioIdUsuario(idUsuario);
    }

    @Override
    public List<String[]> findByEstado(String estado) {
        return cmR.findByEstado(estado);
    }

    @Override
    public List<String[]> findCitasPorUsuarioYFechas(int idUsuario, LocalDate fechaInicio, LocalDate fechaFin) {
        return cmR.findCitasPorUsuarioYFechas(idUsuario, fechaInicio, fechaFin);
    }

    @Override
    public List<String[]> contarCitasPendientesPorUsuario(int idUsuario) {
        return cmR.contarCitasPendientesPorUsuario(idUsuario);
    }
}
