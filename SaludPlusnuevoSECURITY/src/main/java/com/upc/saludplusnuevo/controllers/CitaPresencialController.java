package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.CitaPresencialDTO;
import com.upc.saludplusnuevo.Entities.CitaMedica;
import com.upc.saludplusnuevo.Entities.CitaPresencial;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaMedicaService;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaPresencialService;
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
@RequestMapping("/CitaPresencial")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "Gestión de Citas", description = "Endpoints para detalles de Citas Presenciales")
public class CitaPresencialController {

    @Autowired
    private ICitaPresencialService cpS;

    @Autowired
    private ICitaMedicaService cmS;

    @PostMapping
    @Operation(summary = "Añadir Detalles Presenciales a Cita")
    public ResponseEntity<String> crearCitaPresencial(@RequestBody CitaPresencialDTO citaDTO) {
        ModelMapper mapper = new ModelMapper();
        CitaPresencial citaPresencial = mapper.map(citaDTO, CitaPresencial.class);
        CitaMedica citaMedica = cmS.listId(citaDTO.getIdCita());
        if (citaMedica.getIdCita() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cita Médica base no encontrada.");
        }
        citaPresencial.setCitaMedica(citaMedica);
        cpS.insert(citaPresencial);
        return ResponseEntity.ok("Detalles presenciales registrados para la cita ID " + citaPresencial.getIdCita());
    }
    @GetMapping // <--- ¡IMPORTANTE! Sin ruta extra, responde a /CitaPresencial
    @Operation(summary = "Listar todas las Citas Presenciales")
    public ResponseEntity<List<CitaPresencialDTO>> listar() {
        List<CitaPresencial> lista = cpS.list();
        List<CitaPresencialDTO> listaDTO = new ArrayList<>();
        ModelMapper mapper = new ModelMapper();
        for (CitaPresencial c : lista) {
            listaDTO.add(mapper.map(c, CitaPresencialDTO.class));
        }
        return ResponseEntity.ok(listaDTO);
    }
    @GetMapping("/buscarPorConsultorio") // <--- Angular llama a ESTA ruta
    @Operation(summary = "Buscar por nombre de consultorio")
    public List<CitaPresencialDTO> buscar(@RequestParam String consultorio) {

        // 1. Llamamos al servicio
        List<CitaPresencial> lista = cpS.buscarPorConsultorio(consultorio);

        // 2. Convertimos a DTOs
        List<CitaPresencialDTO> listaDTO = new ArrayList<>();
        ModelMapper mapper = new ModelMapper();

        for (CitaPresencial c : lista) {
            listaDTO.add(mapper.map(c, CitaPresencialDTO.class));
        }

        return listaDTO;
    }
    @GetMapping("/ambulancias")
    @Operation(summary = "Listar Citas con Ambulancia")
    public ResponseEntity<?> listarCitasConAmbulancia() {
        List<String[]> lista = cpS.findCitasConAmbulancia();
        List<CitaPresencialDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen citas que requieran ambulancia");
        }
        for (String[] data : lista) {
            CitaPresencialDTO dto = new CitaPresencialDTO();
            dto.setIdCita(Integer.parseInt(data[0]));
            dto.setDireccion(data[1]);
            dto.setConsultorio(data[2]);
            dto.setPiso(data[3]);
            dto.setLatitud(data[4]);
            dto.setLongitud(data[5]);
            dto.setRequiereAmbulancia(Boolean.parseBoolean(data[6]));
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Detalles Presenciales (Set)")
    public ResponseEntity<String> actualizarCitaPresencial(@RequestBody CitaPresencialDTO citaDTO) {
        CitaPresencial existente = cpS.listId(citaDTO.getIdCita());
        if (existente.getIdCita() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Detalles de cita presencial no encontrados.");
        }
        ModelMapper mapper = new ModelMapper();
        CitaPresencial citaPresencial = mapper.map(citaDTO, CitaPresencial.class);
        // La FK (CitaMedica) se mantiene de la existente
        citaPresencial.setCitaMedica(existente.getCitaMedica());
        cpS.insert(citaPresencial);
        return ResponseEntity.ok("Detalles presenciales actualizados para la cita ID " + citaPresencial.getIdCita());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Detalles Presenciales")
    public ResponseEntity<String> eliminarCitaPresencial(@PathVariable("id") int id) {
        CitaPresencial existente = cpS.listId(id);
        if (existente.getIdCita() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Detalles de cita presencial no encontrados.");
        }
        cpS.delete(id);
        return ResponseEntity.ok("Detalles presenciales de la cita ID " + id + " eliminados.");
    }
}
