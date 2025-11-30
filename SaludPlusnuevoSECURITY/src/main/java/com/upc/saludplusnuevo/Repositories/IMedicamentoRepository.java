package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.Medicamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IMedicamentoRepository extends JpaRepository<Medicamento, Integer> {

    @Query(value = "SELECT * FROM medicamentos WHERE id_cita = ?1", nativeQuery = true)
    List<String[]> findByCitaMedicaIdCita(int idCita);

    @Query(value = "SELECT * FROM medicamentos WHERE nombre = ?1", nativeQuery = true)
    List<String[]> findByNombreExacto(String nombre);

    List<Medicamento> findByNombreContainingIgnoreCase(String nombre);
}
