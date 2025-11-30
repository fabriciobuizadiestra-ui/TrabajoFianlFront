package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.Medicamento;
import java.util.List;

public interface IMedicamentoService {

    // Métodos que usan la Entidad
    public void insert(Medicamento medicamento);
    public void delete(int idMedicamento);
    public Medicamento listId(int idMedicamento);
    public List<Medicamento> list(); // Asegúrate que este exista
    public List<Medicamento> buscarPorNombre(String nombre);
    // Métodos que devuelven List<String[]> (nuevo estilo)
    public List<String[]> findByCitaMedicaIdCita(int idCita); // Modificado
    public List<String[]> findByNombreExacto(String nombre); // Modificado
}
