package com.upc.saludplusnuevo.ServiceImplements; // Asegúrate que coincida con tu carpeta

import com.upc.saludplusnuevo.Entities.Usuario;
import com.upc.saludplusnuevo.Repositories.IUsuarioRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImplement implements IUsuarioService {

    @Autowired
    private IUsuarioRepository uR;

    @Override
    public void insert(Usuario usuario) {
        // .save() sirve tanto para Insertar (ID 0) como para Actualizar (ID > 0)
        uR.save(usuario);
    }

    @Override
    public void delete(int idUsuario) {
        uR.deleteById(idUsuario);
    }

    @Override
    public Usuario listId(int idUsuario) {
        // Si no lo encuentra, devuelve un usuario vacío para no romper el sistema
        return uR.findById(idUsuario).orElse(new Usuario());
    }

    @Override
    public Usuario findByUsername(String username) {
        return uR.findByUsername(username);
    }

    // --- Métodos que usan Query Nativa ---

    @Override
    public List<String[]> list() {
        return uR.listarUsuarios();
    }

    @Override
    public List<String[]> contarPorComunidad(String comunidad) {
        return uR.contarPorComunidad(comunidad);
    }
}