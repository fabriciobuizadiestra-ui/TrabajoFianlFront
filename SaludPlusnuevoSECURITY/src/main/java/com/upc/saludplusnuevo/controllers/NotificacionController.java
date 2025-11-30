package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.NotificacionDTO;
import com.upc.saludplusnuevo.Entities.Notificacion;
import com.upc.saludplusnuevo.Entities.Usuario;
import com.upc.saludplusnuevo.serviceinterfaces.INotificacionService;
import com.upc.saludplusnuevo.serviceinterfaces.IUsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/notificaciones")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Notificaciones", description = "Endpoints para Notificaciones")
@SecurityRequirement(name = "Bearer Authentication")
public class NotificacionController {

    @Autowired
    private INotificacionService nS;

    @Autowired
    private IUsuarioService uS;

    @PostMapping
    @Operation(summary = "Crear Notificación")
    public ResponseEntity<String> crearNotificacion(@RequestBody NotificacionDTO notificacionDTO) {
        ModelMapper mapper = new ModelMapper();
        Notificacion notificacion = mapper.map(notificacionDTO, Notificacion.class);
        Usuario usuario = uS.listId(notificacionDTO.getIdUsuario());
        if (usuario.getIdUsuario() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado.");
        }
        notificacion.setUsuario(usuario);
        notificacion.setFechaEnvio(LocalDate.now());
        nS.insert(notificacion);
        return ResponseEntity.ok("Notificación registrada con exito con el ID " + notificacion.getIdNotificacion());
    }

    @GetMapping("/porusuario/{idUsuario}")
    @Operation(summary = "Listar Notificaciones por Usuario")
    public ResponseEntity<?> listarNotificacionesPorUsuario(@PathVariable("idUsuario") int idUsuario) {
        List<String[]> lista = nS.findByUsuarioIdUsuario(idUsuario);
        List<NotificacionDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen notificaciones para este usuario");
        }
        for (String[] data : lista) {
            NotificacionDTO dto = new NotificacionDTO();
            dto.setIdNotificacion(Integer.parseInt(data[0]));
            dto.setIdUsuario(Integer.parseInt(data[1]));
            dto.setTitulo(data[2]);
            dto.setMensaje(data[3]);
            if (data[4] != null) dto.setFechaEnvio(LocalDate.parse(data[4]));
            dto.setLeido(Boolean.parseBoolean(data[5]));
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping("/marcarleidas/{idUsuario}")
    @Operation(summary = "Marcar Notificaciones como Leídas (Set)")
    public ResponseEntity<String> marcarComoLeidas(@PathVariable("idUsuario") int idUsuario) {
        nS.marcarTodasComoLeidas(idUsuario);
        return ResponseEntity.ok("Notificaciones marcadas como leídas para el usuario " + idUsuario);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Notificación")
    public ResponseEntity<String> eliminarNotificacion(@PathVariable("id") int id) {
        Notificacion existente = nS.listId(id);
        if (existente.getIdNotificacion() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Notificación no encontrada.");
        }
        nS.delete(id);
        return ResponseEntity.ok("Notificación eliminada exitosamente.");
    }
}
