package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.EventoPeligroso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IEventoPeligrosoRepository extends JpaRepository<EventoPeligroso, Integer> {

    // 👇 CORREGIDO: Especificamos las columnas en el orden que el Controller las lee
    // Orden del Controller: 0:id, 1:tipo, 2:descripcion, 3:fecha, 4:ubicacion, 5:latitud, 6:longitud, 7:severidad, 8:estado
    @Query(value = "SELECT id_evento, tipo, descripcion, fecha, ubicacion, latitud, longitud, severidad, estado FROM eventos_peligrosos", nativeQuery = true)
    List<String[]> list();

    // Haz lo mismo para los otros métodos si los usas en el futuro
    @Query(value = "SELECT id_evento, tipo, descripcion, fecha, ubicacion, latitud, longitud, severidad, estado FROM eventos_peligrosos WHERE estado = ?1", nativeQuery = true)
    List<String[]> findByEstado(String estado);

    @Query(value = "SELECT id_evento, tipo, descripcion, fecha, ubicacion, latitud, longitud, severidad, estado FROM eventos_peligrosos WHERE severidad = ?1", nativeQuery = true)
    List<String[]> findBySeveridad(String severidad);

    @Query(value = "SELECT id_evento, tipo, descripcion, fecha, ubicacion, latitud, longitud, severidad, estado FROM eventos_peligrosos WHERE estado = 'En Curso' AND severidad = :severidad", nativeQuery = true)
    List<String[]> findEventosActivosPorSeveridad(@Param("severidad") String severidad);
}