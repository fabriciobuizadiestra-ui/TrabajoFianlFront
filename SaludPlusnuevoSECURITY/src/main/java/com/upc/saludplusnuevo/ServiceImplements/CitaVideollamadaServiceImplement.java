package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.CitaVideollamada;
import com.upc.saludplusnuevo.Repositories.ICitaVideollamadaRepository;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaVideollamadaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaVideollamadaServiceImplement implements ICitaVideollamadaService {

    @Autowired
    private ICitaVideollamadaRepository cvR;

    @Override
    public void insert(CitaVideollamada citaVideollamada) {
        cvR.save(citaVideollamada);
    }

    @Override
    public void delete(int idCitaVideollamada) {
        cvR.deleteById(idCitaVideollamada);
    }

    @Override
    public CitaVideollamada listId(int idCitaVideollamada) {
        return cvR.findById(idCitaVideollamada).orElse(new CitaVideollamada());
    }

    // --- Métodos de listado (Nuevo Estilo) ---
    @Override
    public List<String[]> findByPlataforma(String plataforma) {
        return cvR.findByPlataforma(plataforma);
    }
}