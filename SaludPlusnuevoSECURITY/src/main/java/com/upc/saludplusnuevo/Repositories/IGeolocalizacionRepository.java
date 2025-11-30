package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.Geolocalizacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IGeolocalizacionRepository extends JpaRepository<Geolocalizacion, Integer> {

    // --- ¡ASEGÚRATE DE QUE ESTE MÉTODO ESTÉ ASÍ! ---
    @Query(value = "SELECT * FROM geolocalizacion WHERE id_usuario = ?1", nativeQuery = true)
    List<String[]> findByUsuarioIdUsuario(int idUsuario);
    // --- FIN DE LA CORRECCIÓN ---

    @Query(value = "SELECT * FROM geolocalizacion WHERE id_usuario = :idUsuario ORDER BY fecha DESC LIMIT 1", nativeQuery = true)
    Geolocalizacion findUltimaUbicacion(@Param("idUsuario") int idUsuario);

    // (Añade el método list() si también lo vas a usar)
    @Query(value = "SELECT * FROM geolocalizacion", nativeQuery = true)
    List<String[]> list();
}
