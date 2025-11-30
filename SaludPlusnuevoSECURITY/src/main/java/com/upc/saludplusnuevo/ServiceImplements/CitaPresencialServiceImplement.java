package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.CitaPresencial;
import com.upc.saludplusnuevo.Repositories.ICitaPresencialRepository;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaPresencialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaPresencialServiceImplement implements ICitaPresencialService {

    @Autowired
    private ICitaPresencialRepository cpR;

    @Override
    public void insert(CitaPresencial citaPresencial) {
        cpR.save(citaPresencial);
    }

    @Override
    public void delete(int idCitaPresencial) {
        cpR.deleteById(idCitaPresencial);
    }

    @Override
    public CitaPresencial listId(int idCitaPresencial) {
        return cpR.findById(idCitaPresencial).orElse(new CitaPresencial());
    }

    @Override
    public List<CitaPresencial> list() {
        return cpR.findAll();    }

    // --- Métodos de listado (Nuevo Estilo) ---
    @Override
    public List<String[]> findCitasConAmbulancia() {
        return cpR.findCitasConAmbulancia();
    }

    @Override
    public List<String[]> findByPiso(String piso) {
        return cpR.findByPiso(piso);
    }

    @Override
    public List<CitaPresencial> buscarPorConsultorio(String consultorio) {
        return cpR.findByConsultorioContainingIgnoreCase(consultorio);    }
}
