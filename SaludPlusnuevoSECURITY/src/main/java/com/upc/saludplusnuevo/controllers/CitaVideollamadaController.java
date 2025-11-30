package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.EventoPeligrosoDTO;
import com.upc.saludplusnuevo.Entities.CitaMedica;
import com.upc.saludplusnuevo.Entities.CitaVideollamada;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaMedicaService;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaVideollamadaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/citas-videollamada")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Citas", description = "Endpoints para detalles de Citas por Videollamada")
@SecurityRequirement(name = "Bearer Authentication")
public class CitaVideollamadaController {

    @Autowired
    private ICitaVideollamadaService cvS;

    @Autowired
    private ICitaMedicaService cmS;

    @PostMapping
    @Operation(summary = "Añadir Detalles de Videollamada a Cita")
    public ResponseEntity<String> crearCitaVideollamada(@RequestBody EventoPeligrosoDTO.CitaVideollamadaDTO citaDTO) {
        ModelMapper mapper = new ModelMapper();
        CitaVideollamada citaVideollamada = mapper.map(citaDTO, CitaVideollamada.class);
        CitaMedica citaMedica = cmS.listId(citaDTO.getIdCita());
        if (citaMedica.getIdCita() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cita Médica base no encontrada.");
        }
        citaVideollamada.setCitaMedica(citaMedica);
        cvS.insert(citaVideollamada);
        return ResponseEntity.ok("Detalles de videollamada registrados para la cita ID " + citaVideollamada.getIdCita());
    }

    @GetMapping("/porplataforma/{plataforma}")
    @Operation(summary = "Listar Citas por Plataforma")
    public ResponseEntity<?> listarCitasPorPlataforma(@PathVariable("plataforma") String plataforma) {
        List<String[]> lista = cvS.findByPlataforma(plataforma);
        List<EventoPeligrosoDTO.CitaVideollamadaDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen citas para esa plataforma");
        }
        for (String[] data : lista) {
            EventoPeligrosoDTO.CitaVideollamadaDTO dto = new EventoPeligrosoDTO.CitaVideollamadaDTO();
            dto.setIdCita(Integer.parseInt(data[0]));
            dto.setPlataforma(data[1]);
            dto.setEnlace(data[2]);
            dto.setCodigoAcceso(data[3]);
            dto.setZonaHoraria(data[4]);
            dto.setInstrucciones(data[5]);
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Detalles Videollamada (Set)")
    public ResponseEntity<String> actualizarCitaVideollamada(@RequestBody EventoPeligrosoDTO.CitaVideollamadaDTO citaDTO) {
        CitaVideollamada existente = cvS.listId(citaDTO.getIdCita());
        if (existente.getIdCita() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Detalles de videollamada no encontrados.");
        }
        ModelMapper mapper = new ModelMapper();
        CitaVideollamada citaVideollamada = mapper.map(citaDTO, CitaVideollamada.class);
        citaVideollamada.setCitaMedica(existente.getCitaMedica());
        cvS.insert(citaVideollamada);
        return ResponseEntity.ok("Detalles de videollamada actualizados para la cita ID " + citaVideollamada.getIdCita());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Detalles Videollamada")
    public ResponseEntity<String> eliminarCitaVideollamada(@PathVariable("id") int id) {
        CitaVideollamada existente = cvS.listId(id);
        if (existente.getIdCita() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Detalles de videollamada no encontrados.");
        }
        cvS.delete(id);
        return ResponseEntity.ok("Detalles de videollamada de la cita ID " + id + " eliminados.");
    }
}
