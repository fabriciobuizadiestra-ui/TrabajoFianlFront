package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.CitaVideollamada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ICitaVideollamadaRepository extends JpaRepository<CitaVideollamada, Integer> {

    @Query(value = "SELECT * FROM citas_videollamadas WHERE plataforma = ?1", nativeQuery = true)
    List<String[]> findByPlataforma(String plataforma);
}
