package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.CitaMedicaDTO;
import com.upc.saludplusnuevo.Dtos.ExamenMedicoDTO;
import com.upc.saludplusnuevo.Entities.CitaMedica;
import com.upc.saludplusnuevo.Entities.ExamenMedico;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaMedicaService;
import com.upc.saludplusnuevo.serviceinterfaces.IExamenMedicoService;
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
@RequestMapping("/examenes")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Exámenes", description = "Endpoints para Exámenes Médicos")
@SecurityRequirement(name = "Bearer Authentication")
public class ExamenMedicoController {

    @Autowired
    private IExamenMedicoService emS;

    @Autowired
    private ICitaMedicaService cmS;

    @GetMapping
    @PreAuthorize("hasAuthority('PACIENTE') or hasAuthority('MEDICO')")
    public List<ExamenMedicoDTO> list() {
        return emS.list().stream().map(x -> {
            ModelMapper m = new ModelMapper();
            return m.map(x, ExamenMedicoDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping
    @Operation(summary = "Registrar Examen Médico")
    public ResponseEntity<String> registrarExamen(@RequestBody ExamenMedicoDTO examenDTO) {
        ModelMapper mapper = new ModelMapper();
        ExamenMedico examen = mapper.map(examenDTO, ExamenMedico.class);
        CitaMedica cita = cmS.listId(examenDTO.getIdCita());
        if (cita.getIdCita() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cita no encontrada.");
        }
        examen.setCitaMedica(cita);
        emS.insert(examen);
        return ResponseEntity.ok("Examen registrado con exito con el ID " + examen.getIdExamen());
    }

    @GetMapping("/porcita/{idCita}")
    @Operation(summary = "Listar Exámenes por Cita")
    public ResponseEntity<?> listarExamenesPorCita(@PathVariable("idCita") int idCita) {
        List<String[]> lista = emS.findByCitaMedicaIdCita(idCita);
        List<ExamenMedicoDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen exámenes para esta cita");
        }
        for (String[] data : lista) {
            ExamenMedicoDTO dto = new ExamenMedicoDTO();
            dto.setIdExamen(Integer.parseInt(data[0]));
            dto.setIdCita(Integer.parseInt(data[1]));
            dto.setTipoExamen(data[2]);
            if (data[3] != null) dto.setFecha(LocalDate.parse(data[3]));
            dto.setResultado(data[4]);
            dto.setArchivoUrl(data[5]);
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Examen Médico (Set)")
    public ResponseEntity<String> actualizarExamen(@RequestBody ExamenMedicoDTO examenDTO) {
        ExamenMedico existente = emS.listId(examenDTO.getIdExamen());
        if (existente.getIdExamen() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Examen no encontrado.");
        }
        ModelMapper mapper = new ModelMapper();
        ExamenMedico examen = mapper.map(examenDTO, ExamenMedico.class);
        // Asegura que la FK a Cita no se pierda
        examen.setCitaMedica(existente.getCitaMedica());
        emS.insert(examen);
        return ResponseEntity.ok("Examen actualizado con éxito.");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Examen Médico")
    public ResponseEntity<String> eliminarExamen(@PathVariable("id") int id) {
        ExamenMedico existente = emS.listId(id);
        if (existente.getIdExamen() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Examen no encontrado.");
        }
        emS.delete(id);
        return ResponseEntity.ok("Examen eliminado exitosamente.");
    }
}
