package com.upc.saludplusnuevo.Repositories;

import com.upc.saludplusnuevo.Entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IRoleRepository extends JpaRepository<Role, Integer> {

    @Query(value = "SELECT id_rol, nombre, descripcion, activo FROM roles", nativeQuery = true)
    List<String[]> listarRoles();

    @Query(value = "SELECT id_rol, nombre, descripcion, activo FROM roles WHERE activo = true", nativeQuery = true)
    List<String[]> findActivos();
}


