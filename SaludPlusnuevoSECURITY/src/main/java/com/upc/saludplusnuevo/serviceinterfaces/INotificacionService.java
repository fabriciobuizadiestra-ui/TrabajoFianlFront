package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.Notificacion;
import java.util.List;

public interface INotificacionService {

    // Métodos que usan la Entidad
    public void insert(Notificacion notificacion);
    public void delete(int idNotificacion);
    public Notificacion listId(int idNotificacion);
    public void marcarTodasComoLeidas(int idUsuario); // Esto es un UPDATE, no devuelve lista

    // Métodos que devuelven List<String[]> (nuevo estilo)
    public List<String[]> list(); // Modificado
    public List<String[]> findByUsuarioIdUsuario(int idUsuario); // Modificado
    public List<String[]> findByUsuarioIdUsuarioAndLeido(int idUsuario, boolean leido); // Modificado
}