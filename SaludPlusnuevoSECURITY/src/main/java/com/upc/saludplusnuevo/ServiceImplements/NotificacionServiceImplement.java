package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.Notificacion;
import com.upc.saludplusnuevo.Repositories.INotificacionRepository;
import com.upc.saludplusnuevo.serviceinterfaces.INotificacionService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificacionServiceImplement implements INotificacionService {

    @Autowired
    private INotificacionRepository nR;
    @Override
    public void insert(Notificacion notificacion) {
        nR.save(notificacion);
    }

    @Override
    public void delete(int idNotificacion) {
        nR.deleteById(idNotificacion);
    }

    @Override
    public Notificacion listId(int idNotificacion) {
        return nR.findById(idNotificacion).orElse(new Notificacion());
    }

    @Override
    @Transactional
    public void marcarTodasComoLeidas(int idUsuario) {
        nR.marcarTodasComoLeidas(idUsuario);
    }

    @Override
    public List<String[]> list() {
        return nR.listarNotificaciones();
    }

    @Override
    public List<String[]> findByUsuarioIdUsuario(int idUsuario) {
        return nR.findByUsuarioIdUsuario(idUsuario);
    }

    @Override
    public List<String[]> findByUsuarioIdUsuarioAndLeido(int idUsuario, boolean leido) {
        return nR.findByUsuarioIdUsuarioAndLeido(idUsuario, leido);
    }
}