package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.EducacionSalud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IEducacionSaludRepository extends JpaRepository<EducacionSalud, Integer> {


    @Query(value = "SELECT * FROM educacion_salud", nativeQuery = true)
    List<String[]> list();

    @Query(value = "SELECT * FROM educacion_salud WHERE tipo = ?1", nativeQuery = true)
    List<String[]> findByTipo(String tipo);

    @Query(value = "SELECT * FROM educacion_salud WHERE titulo LIKE %?1%", nativeQuery = true)
    List<String[]> findByTituloConteniendo(String palabraClave);
}
