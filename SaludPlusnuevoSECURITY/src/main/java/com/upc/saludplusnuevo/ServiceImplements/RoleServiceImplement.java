package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.Role;
import com.upc.saludplusnuevo.Repositories.IRoleRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImplement implements IRoleService {

    @Autowired
    private IRoleRepository rR;

    @Override
    public void insert(Role role) {
        rR.save(role);
    }

    @Override
    public void delete(int idRole) {
        rR.deleteById(idRole);
    }

    @Override
    public Role listId(int idRole) {
        return rR.findById(idRole).orElse(new Role());
    }

    // --- Métodos de listado (Nuevo Estilo) ---
    @Override
    public List<String[]> list() {
        return rR.listarRoles();
    }

    @Override
    public List<String[]> findActivos() {
        return rR.findActivos();
    }
}