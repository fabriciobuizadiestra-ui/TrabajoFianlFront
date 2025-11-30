package com.upc.saludplusnuevo.ServiceImplements;

import com.upc.saludplusnuevo.Entities.Geolocalizacion;
import com.upc.saludplusnuevo.Repositories.IGeolocalizacionRepository;
import com.upc.saludplusnuevo.serviceinterfaces.IGeolocalizacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeolocalizacionServiceImplement implements IGeolocalizacionService {

    @Autowired
    private IGeolocalizacionRepository gR;

    @Override
    public void insert(Geolocalizacion geolocalizacion) { gR.save(geolocalizacion); }

    @Override
    public void delete(int idGeolocalizacion) { gR.deleteById(idGeolocalizacion); }

    @Override
    public Geolocalizacion listId(int idGeolocalizacion) { return gR.findById(idGeolocalizacion).orElse(new Geolocalizacion()); }

    @Override
    public Geolocalizacion findUltimaUbicacion(int idUsuario) { return gR.findUltimaUbicacion(idUsuario); }

    @Override
    public List<String[]> findByUsuarioIdUsuario(int idUsuario) {
        return gR.findByUsuarioIdUsuario(idUsuario); // Llama al método del repo
    }

    @Override
    public List<Geolocalizacion> list() {
        return gR.findAll();
    }


}
