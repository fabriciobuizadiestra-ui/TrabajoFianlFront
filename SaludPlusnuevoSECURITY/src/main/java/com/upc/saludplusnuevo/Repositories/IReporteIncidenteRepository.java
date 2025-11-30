package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.ReporteIncidente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface IReporteIncidenteRepository extends JpaRepository<ReporteIncidente, Integer> {

    // --- ¡AGREGA ESTE MÉTODO! ---
    @Query(value = "SELECT * FROM reportes_incidentes", nativeQuery = true)
    List<String[]> list();
    // --- FIN ---

    @Query(value = "SELECT * FROM reportes_incidentes WHERE tipo_incidente = ?1", nativeQuery = true)
    List<String[]> findByTipoIncidente(String tipoIncidente);

    @Query(value = "SELECT * FROM reportes_incidentes WHERE fecha BETWEEN ?1 AND ?2", nativeQuery = true)
    List<String[]> findIncidentesEntreFechas(LocalDate fechaInicio, LocalDate fechaFin);
}
