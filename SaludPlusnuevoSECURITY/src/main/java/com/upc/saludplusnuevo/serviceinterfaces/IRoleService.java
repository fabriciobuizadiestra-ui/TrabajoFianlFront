package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.Role;
import java.util.List;

public interface IRoleService {


    public void insert(Role role);
    public void delete(int idRole);
    public Role listId(int idRole);
    public List<String[]> list(); // Modificado
    public List<String[]> findActivos(); // Modificado
}
