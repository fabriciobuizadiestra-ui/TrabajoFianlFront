package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.EventoPeligrosoDTO;
import com.upc.saludplusnuevo.Entities.EventoPeligroso;
import com.upc.saludplusnuevo.serviceinterfaces.IEventoPeligrosoService;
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
@RequestMapping("/eventos-peligrosos")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Eventos", description = "Endpoints para Eventos Peligrosos")
public class EventoPeligrosoController {

    @Autowired
    private IEventoPeligrosoService epS;

    @PostMapping
    @Operation(summary = "Crear Evento Peligroso (Público)")
    public ResponseEntity<String> registrarEvento(@RequestBody EventoPeligrosoDTO eventoDTO) {
        ModelMapper mapper = new ModelMapper();
        EventoPeligroso evento = mapper.map(eventoDTO, EventoPeligroso.class);
        evento.setFecha(LocalDate.now());
        epS.insert(evento);
        return ResponseEntity.ok("Evento registrado con exito con el ID " + evento.getIdEvento());
    }

    @GetMapping
    @Operation(summary = "Listar Eventos Peligrosos (Público)")
    public ResponseEntity<?> listarEventos() {
        List<String[]> lista = epS.list();
        List<EventoPeligrosoDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen eventos registrados");
        }
        for (String[] data : lista) {
            EventoPeligrosoDTO dto = new EventoPeligrosoDTO();
            dto.setIdEvento(Integer.parseInt(data[0]));
            dto.setTipo(data[1]);
            dto.setDescripcion(data[2]);
            if (data[3] != null) dto.setFecha(LocalDate.parse(data[3]));
            dto.setUbicacion(data[4]);
            dto.setLatitud(data[5]);
            dto.setLongitud(data[6]);
            dto.setSeveridad(data[7]);
            dto.setEstado(data[8]);
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Evento (Set)")
    public ResponseEntity<String> actualizarEvento(@RequestBody EventoPeligrosoDTO eventoDTO) {
        EventoPeligroso existente = epS.listId(eventoDTO.getIdEvento());
        if (existente.getIdEvento() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado.");
        }
        ModelMapper mapper = new ModelMapper();
        EventoPeligroso evento = mapper.map(eventoDTO, EventoPeligroso.class);
        if (evento.getFecha() == null) {
            evento.setFecha(existente.getFecha());
        }
        epS.insert(evento);
        return ResponseEntity.ok("Evento actualizado con éxito.");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Evento")
    public ResponseEntity<String> eliminarEvento(@PathVariable("id") int id) {
        EventoPeligroso existente = epS.listId(id);
        if (existente.getIdEvento() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evento no encontrado.");
        }
        epS.delete(id);
        return ResponseEntity.ok("Evento eliminado exitosamente.");
    }
}
