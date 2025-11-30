package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ICitaMedicaRepository extends JpaRepository<CitaMedica, Integer> {

    @Query(value = "SELECT id_cita, fecha, hora, tipo, estado, motivo, duracion_min, creado_en, id_usuario FROM citas_medicas", nativeQuery = true)
    List<String[]> listarCitas();

    @Query(value = "SELECT id_cita, fecha, hora, tipo, estado, motivo, duracion_min, creado_en, id_usuario FROM citas_medicas WHERE id_usuario = ?1", nativeQuery = true)
    List<String[]> findByUsuarioIdUsuario(int idUsuario);

    @Query(value = "SELECT id_cita, fecha, hora, tipo, estado, motivo, duracion_min, creado_en, id_usuario FROM citas_medicas WHERE estado = ?1", nativeQuery = true)
    List<String[]> findByEstado(String estado);

    @Query(value = "SELECT * FROM citas_medicas WHERE id_usuario = ?1 AND fecha BETWEEN ?2 AND ?3", nativeQuery = true)
    List<String[]> findCitasPorUsuarioYFechas(int idUsuario, LocalDate fechaInicio, LocalDate fechaFin);

    @Query(value = "SELECT COUNT(*) FROM citas_medicas WHERE id_usuario = ?1 AND estado = 'Pendiente'", nativeQuery = true)
    List<String[]> contarCitasPendientesPorUsuario(int idUsuario);
}