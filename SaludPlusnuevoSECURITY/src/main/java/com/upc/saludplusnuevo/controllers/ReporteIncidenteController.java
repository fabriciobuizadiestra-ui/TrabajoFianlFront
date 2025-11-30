package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.MedicamentoDTO;
import com.upc.saludplusnuevo.Dtos.ReporteIncidenteDTO;
import com.upc.saludplusnuevo.Entities.Medicamento;
import com.upc.saludplusnuevo.Entities.ReporteIncidente;
import com.upc.saludplusnuevo.serviceinterfaces.IReporteIncidenteService;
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
@RequestMapping("/reportes-incidentes")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Incidentes", description = "Endpoints para Reporte de Incidentes")
@SecurityRequirement(name = "Bearer Authentication")
public class ReporteIncidenteController {

    @Autowired
    private IReporteIncidenteService riS;

    @GetMapping
    @PreAuthorize("hasAuthority('PACIENTE')")
    public List<ReporteIncidenteDTO> list() {
        return riS.list().stream().map(x -> {
            ModelMapper m = new ModelMapper();
            return m.map(x, ReporteIncidenteDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping
    @Operation(summary = "Crear Reporte de Incidente")
    public ResponseEntity<String> registrarIncidente(@RequestBody ReporteIncidenteDTO reporteDTO) {
        ModelMapper mapper = new ModelMapper();
        ReporteIncidente reporte = mapper.map(reporteDTO, ReporteIncidente.class);
        riS.insert(reporte);
        return ResponseEntity.ok("Incidente registrado con exito con el ID " + reporte.getIdReporte());
    }

    @GetMapping
    @Operation(summary = "Listar todos los Reportes")
    public ResponseEntity<List<ReporteIncidenteDTO>> listar() {
        List<ReporteIncidente> lista = riS.list();
        List<ReporteIncidenteDTO> listaDTO = new ArrayList<>();
        ModelMapper mapper = new ModelMapper();

        for (ReporteIncidente r : lista) {
            ReporteIncidenteDTO dto = mapper.map(r, ReporteIncidenteDTO.class);
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Incidente (Set)")
    public ResponseEntity<String> actualizarIncidente(@RequestBody ReporteIncidenteDTO reporteDTO) {
        ReporteIncidente existente = riS.listId(reporteDTO.getIdReporte());
        if (existente.getIdReporte() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Incidente no encontrado.");
        }
        ModelMapper mapper = new ModelMapper();
        ReporteIncidente reporte = mapper.map(reporteDTO, ReporteIncidente.class);
        riS.insert(reporte);
        return ResponseEntity.ok("Incidente actualizado con éxito.");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Incidente")
    public ResponseEntity<String> eliminarIncidente(@PathVariable("id") int id) {
        ReporteIncidente existente = riS.listId(id);
        if (existente.getIdReporte() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Incidente no encontrado.");
        }
        riS.delete(id);
        return ResponseEntity.ok("Incidente eliminado exitosamente.");
    }
}
