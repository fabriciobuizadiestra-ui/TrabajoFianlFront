package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.GeolocalizacionDTO;
import com.upc.saludplusnuevo.Dtos.ReporteIncidenteDTO;
import com.upc.saludplusnuevo.Entities.Geolocalizacion;
import com.upc.saludplusnuevo.Entities.Usuario;
import com.upc.saludplusnuevo.serviceinterfaces.IGeolocalizacionService;
import com.upc.saludplusnuevo.serviceinterfaces.IUsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/geolocalizacion")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Geolocalización", description = "Endpoints para Geolocalización")
@SecurityRequirement(name = "Bearer Authentication")
public class GeolocalizacionController {

    @Autowired
    private IGeolocalizacionService gS;

    @Autowired
    private IUsuarioService uS;

    @GetMapping
    @PreAuthorize("hasAuthority('MEDICO')")
    public List<GeolocalizacionDTO> list() {
        return gS.list().stream().map(x -> {
            ModelMapper m = new ModelMapper();
            return m.map(x, GeolocalizacionDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping
    @Operation(summary = "Registrar Ubicación")
    public ResponseEntity<String> registrarUbicacion(@RequestBody GeolocalizacionDTO geoDTO) {
        ModelMapper mapper = new ModelMapper();
        Geolocalizacion geo = mapper.map(geoDTO, Geolocalizacion.class);
        Usuario usuario = uS.listId(geoDTO.getIdUsuario());
        if (usuario.getIdUsuario() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado.");
        }
        geo.setUsuario(usuario);
        geo.setFecha(LocalDate.now());
        gS.insert(geo);
        return ResponseEntity.ok("Ubicación registrada con exito con el ID " + geo.getIdGeolocalizacion());
    }

    @GetMapping("/porusuario/{idUsuario}")
    @Operation(summary = "Listar Ubicaciones por Usuario")
    public ResponseEntity<?> listarUbicacionesPorUsuario(@PathVariable("idUsuario") int idUsuario) {
        List<String[]> lista = gS.findByUsuarioIdUsuario(idUsuario);
        List<GeolocalizacionDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen ubicaciones para este usuario");
        }
        for (String[] data : lista) {
            GeolocalizacionDTO dto = new GeolocalizacionDTO();
            dto.setIdGeolocalizacion(Integer.parseInt(data[0]));
            dto.setIdUsuario(Integer.parseInt(data[1]));
            dto.setLatitud(data[2]);
            dto.setLongitud(data[3]);
            if (data[4] != null) dto.setFecha(LocalDate.parse(data[4]));
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Ubicación")
    public ResponseEntity<String> eliminarUbicacion(@PathVariable("id") int id) {
        Geolocalizacion existente = gS.listId(id);
        if (existente.getIdGeolocalizacion() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ubicación no encontrada.");
        }
        gS.delete(id);
        return ResponseEntity.ok("Ubicación eliminada exitosamente.");
    }
}
