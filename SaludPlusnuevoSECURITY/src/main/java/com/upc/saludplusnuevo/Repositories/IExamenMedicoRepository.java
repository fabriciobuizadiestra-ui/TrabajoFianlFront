package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.ExamenMedico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IExamenMedicoRepository extends JpaRepository<ExamenMedico, Integer> {

    @Query(value = "SELECT * FROM examenes_medicos WHERE id_cita = ?1", nativeQuery = true)
    List<String[]> findByCitaMedicaIdCita(int idCita);

    @Query(value = "SELECT * FROM examenes_medicos WHERE tipo_examen LIKE %?1%", nativeQuery = true)
    List<String[]> findByTipoExamenConteniendo(String tipo);
}
