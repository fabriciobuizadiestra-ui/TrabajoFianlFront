package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.HistoriaClinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IHistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Integer> {

    @Query(value = "SELECT * FROM historias_clinicas WHERE id_usuario = ?1", nativeQuery = true)
    List<String[]> findByUsuarioIdUsuario(int idUsuario);

    @Query(value = "SELECT * FROM historias_clinicas WHERE enfermedades_cronicas LIKE %?1%", nativeQuery = true)
    List<String[]> findByEnfermedadCronica(String enfermedad);

    @Query(value = "SELECT * FROM historias_clinicas WHERE alergias LIKE %?1%", nativeQuery = true)
    List<String[]> findByAlergia(String alergia);
}