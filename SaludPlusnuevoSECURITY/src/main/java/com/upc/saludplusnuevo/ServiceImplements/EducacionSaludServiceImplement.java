package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.EducacionSalud;
import com.upc.saludplusnuevo.Repositories.IEducacionSaludRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IEducacionSaludService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EducacionSaludServiceImplement implements IEducacionSaludService {

    @Autowired
    private IEducacionSaludRepository esR;

    // ... (métodos insert, delete, listId) ...
    @Override
    public void insert(EducacionSalud educacionSalud) { esR.save(educacionSalud); }
    @Override
    public void delete(int idEducacionSalud) { esR.deleteById(idEducacionSalud); }
    @Override
    public EducacionSalud listId(int idEducacionSalud) { return esR.findById(idEducacionSalud).orElse(new EducacionSalud()); }


    @Override
    public List<String[]> list() {
        return esR.list();
    }

    @Override
    public List<String[]> findByTipo(String tipo) {
        return esR.findByTipo(tipo);
    }

    @Override
    public List<String[]> findByTituloConteniendo(String palabraClave) {
        return esR.findByTituloConteniendo(palabraClave);
    }
}