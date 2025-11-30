package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.CitaMedicaDTO;
import com.upc.saludplusnuevo.Dtos.CitaPendienteCountDTO;
import com.upc.saludplusnuevo.Entities.CitaMedica;
import com.upc.saludplusnuevo.Entities.Usuario;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaMedicaService;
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
@RequestMapping("/citas")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Citas", description = "Endpoints para administrar Citas Médicas")
@SecurityRequirement(name = "Bearer Authentication")
public class CitaMedicaController {

    @Autowired
    private ICitaMedicaService cmS;

    @Autowired
    private IUsuarioService uS; // Para buscar el usuario



    @PostMapping
    @Operation(summary = "Crear Cita Médica", description = "Registra una nueva cita médica.")
    public ResponseEntity<String> crearCita(@RequestBody CitaMedicaDTO citaDTO) {

        ModelMapper mapper = new ModelMapper();
        CitaMedica citaMedica = mapper.map(citaDTO, CitaMedica.class);

        Usuario usuario = uS.listId(citaDTO.getIdUsuario());
        if (usuario.getIdUsuario() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado.");
        }
        citaMedica.setUsuario(usuario);

        cmS.insert(citaMedica);

        return ResponseEntity.ok("Cita registrada con exito con el ID " + citaMedica.getIdCita());
    }

    @GetMapping
    @Operation(summary = "Listar todas las Citas")
    @PreAuthorize("hasAuthority('PACIENTE') or hasAuthority('MEDICO')")
    public ResponseEntity<List<CitaMedicaDTO>> list() {

        List<CitaMedica> lista = cmS.list();
        ModelMapper mapper = new ModelMapper();

        List<CitaMedicaDTO> listaDTO = lista.stream().map(c -> {
            CitaMedicaDTO dto = mapper.map(c, CitaMedicaDTO.class);
            // Aseguramos el ID del usuario usando el getter del DTO
            if (c.getUsuario() != null) {
                dto.setIdUsuario(c.getUsuario().getIdUsuario());
            }
            return dto;
        }).collect(Collectors.toList());

        return ResponseEntity.ok(listaDTO);
    }

    @GetMapping("/porusuario/{idUsuario}")
    @Operation(summary = "Listar Citas por Usuario", description = "Obtiene todas las citas de un usuario específico.")
    public ResponseEntity<?> listarCitasPorUsuario(@PathVariable("idUsuario") int idUsuario) {

        List<String[]> lista = cmS.findByUsuarioIdUsuario(idUsuario);
        List<CitaMedicaDTO> listaDTO = new ArrayList<>();

        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen citas para este usuario");
        }

        // Mapeo Manual: id_cita, fecha, hora, tipo, estado, motivo, duracion_min, creado_en, id_usuario
        for (String[] data : lista) {
            CitaMedicaDTO dto = new CitaMedicaDTO();
            dto.setIdCita(Integer.parseInt(data[0]));
            if (data[1] != null) dto.setFecha(LocalDate.parse(data[1]));
            dto.setHora(data[2]);
            dto.setTipo(data[3]);
            dto.setEstado(data[4]);
            dto.setMotivo(data[5]);
            dto.setDuracionMin(Integer.parseInt(data[6]));
            if (data[7] != null) dto.setCreadoEn(LocalDate.parse(data[7]));
            dto.setIdUsuario(Integer.parseInt(data[8]));
            listaDTO.add(dto);
        }

        return ResponseEntity.ok(listaDTO);
    }

    @GetMapping("/reporte/pendientes/{idUsuario}")
    @Operation(summary = "Contar Citas Pendientes por Usuario", description = "Reporte de citas pendientes.")
    public ResponseEntity<?> contarCitasPendientes(@PathVariable("idUsuario") int idUsuario) {

        List<String[]> resultado = cmS.contarCitasPendientesPorUsuario(idUsuario);
        List<CitaPendienteCountDTO> listaCount = new ArrayList<>();

        if (resultado.isEmpty() || Integer.parseInt(resultado.get(0)[0]) == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existen citas pendientes");
        }

        for (String[] data : resultado) {
            CitaPendienteCountDTO dto = new CitaPendienteCountDTO();
            dto.setCantidadCitasPendientes(Integer.parseInt(data[0]));
            listaCount.add(dto);
        }

        return ResponseEntity.ok(listaCount);
    }
}
