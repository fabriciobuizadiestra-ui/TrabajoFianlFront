package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface INotificacionRepository extends JpaRepository<Notificacion, Integer> {

    // --- ¡AGREGA ESTE MÉTODO! ---
    @Query(value = "SELECT * FROM notificaciones", nativeQuery = true)
    List<String[]> listarNotificaciones();
    // --- FIN ---

    @Query(value = "SELECT * FROM notificaciones WHERE id_usuario = ?1", nativeQuery = true)
    List<String[]> findByUsuarioIdUsuario(int idUsuario);

    @Query(value = "SELECT * FROM notificaciones WHERE id_usuario = ?1 AND leido = ?2", nativeQuery = true)
    List<String[]> findByUsuarioIdUsuarioAndLeido(int idUsuario, boolean leido);

    @Modifying
    @Query(value = "UPDATE notificaciones SET leido = true WHERE id_usuario = :idUsuario", nativeQuery = true)
    void marcarTodasComoLeidas(@Param("idUsuario") int idUsuario);
}
