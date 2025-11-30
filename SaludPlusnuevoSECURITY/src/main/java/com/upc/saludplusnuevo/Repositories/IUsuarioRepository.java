package com.upc.saludplusnuevo.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.upc.saludplusnuevo.Entities.Usuario;

import java.util.List;

@Repository
public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Método necesario para el Login (Spring Security)
    public Usuario findByUsername(String username);

    // Consulta nativa para listar (Devuelve Array de Strings)
    // NOTA: El orden de las columnas AQUÍ debe coincidir con el Integer.parseInt(data[X]) del Controller
    @Query(value = "SELECT id_usuario, nombre, dni, correo, telefono, direccion, comunidad, username FROM usuarios", nativeQuery = true)
    List<String[]> listarUsuarios();

    // Consulta nativa para el reporte
    @Query(value = "SELECT COUNT(*) FROM usuarios WHERE comunidad = ?1", nativeQuery = true)
    List<String[]> contarPorComunidad(String comunidad);
}