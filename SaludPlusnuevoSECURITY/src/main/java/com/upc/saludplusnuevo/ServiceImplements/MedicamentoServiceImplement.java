package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.Medicamento;
import com.upc.saludplusnuevo.Repositories.IMedicamentoRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IMedicamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicamentoServiceImplement implements IMedicamentoService {

    @Autowired
    private IMedicamentoRepository mR;

    @Override
    public void insert(Medicamento medicamento) {
        mR.save(medicamento);
    }

    @Override
    public void delete(int idMedicamento) {
        mR.deleteById(idMedicamento);
    }

    @Override
    public Medicamento listId(int idMedicamento) {
        return mR.findById(idMedicamento).orElse(new Medicamento());
    }

    @Override
    public List<Medicamento> list() {
        return mR.findAll();    }

    @Override
    public List<Medicamento> buscarPorNombre(String nombre) {
        return mR.findByNombreContainingIgnoreCase(nombre);
    }

    // --- Métodos de listado (Nuevo Estilo) ---
    @Override
    public List<String[]> findByCitaMedicaIdCita(int idCita) {
        return mR.findByCitaMedicaIdCita(idCita);
    }

    @Override
    public List<String[]> findByNombreExacto(String nombre) {
        return mR.findByNombreExacto(nombre);
    }
}
