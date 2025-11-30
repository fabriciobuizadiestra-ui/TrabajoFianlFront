package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.Usuario;
import java.util.List;

public interface IUsuarioService {

    // Métodos CRUD básicos usando la Entidad
    public void insert(Usuario usuario);
    public void delete(int idUsuario);

    // Este método devuelve la ENTIDAD completa (Vital para el Editar/GetById)
    public Usuario listId(int idUsuario);

    // Métodos de consulta específica (Listados ligeros)
    public List<String[]> list();
    public List<String[]> contarPorComunidad(String comunidad);

    // Opcional: Buscar por username
    public Usuario findByUsername(String username);
}