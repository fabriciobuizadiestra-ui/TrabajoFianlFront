package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.HistoriaClinica;
import com.upc.saludplusnuevo.Repositories.IHistoriaClinicaRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IHistoriaClinicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoriaClinicaServiceImplement implements IHistoriaClinicaService {

    @Autowired
    private IHistoriaClinicaRepository hcR;

    @Override
    public List<HistoriaClinica> list() {
        return hcR.findAll();
    }

    @Override
    public void insert(HistoriaClinica historiaClinica) {
        hcR.save(historiaClinica);
    }

    @Override
    public void delete(int idHistoriaClinica) {
        hcR.deleteById(idHistoriaClinica);
    }

    @Override
    public HistoriaClinica listId(int idHistoriaClinica) {
        return hcR.findById(idHistoriaClinica).orElse(new HistoriaClinica());
    }

    // --- Métodos de listado (Nuevo Estilo) ---
    @Override
    public List<String[]> findByUsuarioIdUsuario(int idUsuario) {
        return hcR.findByUsuarioIdUsuario(idUsuario);
    }

    @Override
    public List<String[]> findByEnfermedadCronica(String enfermedad) {
        return hcR.findByEnfermedadCronica(enfermedad);
    }

    @Override
    public List<String[]> findByAlergia(String alergia) {
        return hcR.findByAlergia(alergia);
    }
}
