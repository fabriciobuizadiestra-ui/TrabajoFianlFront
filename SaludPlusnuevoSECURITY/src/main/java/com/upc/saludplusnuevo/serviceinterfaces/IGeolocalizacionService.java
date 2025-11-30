package com.upc.saludplusnuevo.serviceinterfaces;

import com.upc.saludplusnuevo.Entities.Geolocalizacion;
import java.util.List;

public interface IGeolocalizacionService {

    // Métodos de Entidad
    public void insert(Geolocalizacion geolocalizacion);
    public void delete(int idGeolocalizacion);
    public Geolocalizacion listId(int idGeolocalizacion);
    public Geolocalizacion findUltimaUbicacion(int idUsuario);
    public List<String[]> findByUsuarioIdUsuario(int idUsuario);
    public List<Geolocalizacion> list();
}
