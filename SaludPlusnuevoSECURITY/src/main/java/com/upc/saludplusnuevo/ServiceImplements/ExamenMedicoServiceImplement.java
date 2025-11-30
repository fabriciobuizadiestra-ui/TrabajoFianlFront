package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Dtos.ExamenMedicoDTO;
import com.upc.saludplusnuevo.Entities.ExamenMedico;
import com.upc.saludplusnuevo.Repositories.IExamenMedicoRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IExamenMedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamenMedicoServiceImplement implements IExamenMedicoService {

    @Autowired
    private IExamenMedicoRepository emR;

    @Override
    public List<ExamenMedico> list() {
        return emR.findAll();
    }

    @Override
    public void insert(ExamenMedico examenMedico) {
        emR.save(examenMedico);
    }

    @Override
    public void delete(int idExamenMedico) {
        emR.deleteById(idExamenMedico);
    }

    @Override
    public ExamenMedico listId(int idExamenMedico) {
        return emR.findById(idExamenMedico).orElse(new ExamenMedico());
    }

    // --- Métodos de listado (Nuevo Estilo) ---
    @Override
    public List<String[]> findByCitaMedicaIdCita(int idCita) {
        return emR.findByCitaMedicaIdCita(idCita);
    }

    @Override
    public List<String[]> findByTipoExamenConteniendo(String tipo) {
        return emR.findByTipoExamenConteniendo(tipo);
    }
}