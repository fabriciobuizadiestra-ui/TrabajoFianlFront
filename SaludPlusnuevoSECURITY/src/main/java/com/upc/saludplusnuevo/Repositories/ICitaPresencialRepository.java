package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.CitaPresencial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ICitaPresencialRepository extends JpaRepository<CitaPresencial, Integer> {

    @Query(value = "SELECT * FROM citas_presenciales WHERE requiere_ambulancia = true", nativeQuery = true)
    List<String[]> findCitasConAmbulancia();

    @Query(value = "SELECT * FROM citas_presenciales WHERE piso = ?1", nativeQuery = true)
    List<String[]> findByPiso(String piso);

    List<CitaPresencial> findByConsultorioContainingIgnoreCase(String consultorio);
}
