package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.CitaMedicaDTO;
import com.upc.saludplusnuevo.Dtos.HistoriaClinicaDTO;
import com.upc.saludplusnuevo.Entities.ExamenMedico;
import com.upc.saludplusnuevo.Entities.HistoriaClinica;
import com.upc.saludplusnuevo.Entities.Medicamento;
import com.upc.saludplusnuevo.Entities.Usuario;
import com.upc.saludplusnuevo.serviceinterfaces.IExamenMedicoService;
import com.upc.saludplusnuevo.serviceinterfaces.IHistoriaClinicaService;
import com.upc.saludplusnuevo.serviceinterfaces.IMedicamentoService;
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
@RequestMapping("/historias")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Historias Clínicas", description = "Endpoints para Historias Clínicas")
@SecurityRequirement(name = "Bearer Authentication")
public class HistoriaClinicaController {

    @Autowired
    private IHistoriaClinicaService hcS;

    @Autowired
    private IUsuarioService uS;
    @Autowired
    private IExamenMedicoService emS;
    @Autowired
    private IMedicamentoService mS;

    @GetMapping
    @PreAuthorize("hasAuthority('PACIENTE')")
    public List<HistoriaClinicaDTO> list() {
        return hcS.list().stream().map(x -> {
            ModelMapper m = new ModelMapper();
            return m.map(x, HistoriaClinicaDTO.class);
        }).collect(Collectors.toList());
    }

    @PostMapping
    @Operation(summary = "Crear Historia Clínica")
    public ResponseEntity<String> registrarHistoria(@RequestBody HistoriaClinicaDTO historiaDTO) {
        ModelMapper mapper = new ModelMapper();
        HistoriaClinica historia = mapper.map(historiaDTO, HistoriaClinica.class);

        Usuario usuario = uS.listId(historiaDTO.getIdUsuario());
        if (usuario.getIdUsuario() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado.");
        }
        historia.setUsuario(usuario);

        if (historiaDTO.getIdExamen() > 0) {
            ExamenMedico examen = emS.listId(historiaDTO.getIdExamen());
            if(examen.getIdExamen() != 0) historia.setExamenMedico(examen);
        }
        if (historiaDTO.getIdMedicamento() > 0) {
            Medicamento med = mS.listId(historiaDTO.getIdMedicamento());
            if(med.getIdMedicamento() != 0) historia.setMedicamento(med);
        }

        hcS.insert(historia);
        return ResponseEntity.ok("Historia clínica registrada con exito con el ID " + historia.getIdHistoria());
    }

    @GetMapping("/porusuario/{idUsuario}")
    @Operation(summary = "Listar Historial por Usuario")
    public ResponseEntity<?> listarHistorialPorUsuario(@PathVariable("idUsuario") int idUsuario) {
        List<String[]> lista = hcS.findByUsuarioIdUsuario(idUsuario);
        List<HistoriaClinicaDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existe historial para este usuario");
        }
        for (String[] data : lista) {
            HistoriaClinicaDTO dto = new HistoriaClinicaDTO();
            dto.setIdHistoria(Integer.parseInt(data[0]));
            dto.setIdUsuario(Integer.parseInt(data[1]));
            if (data[2] != null) dto.setIdExamen(Integer.parseInt(data[2]));
            if (data[3] != null) dto.setIdMedicamento(Integer.parseInt(data[3]));
            if (data[4] != null) dto.setFechaCreacion(LocalDate.parse(data[4]));
            dto.setAlergias(data[5]);
            dto.setAntecedentes(data[6]);
            dto.setEnfermedadesCronicas(data[7]);
            dto.setDetalle(data[8]);
            dto.setDiagnostico(data[9]);
            dto.setTratamientos(data[10]);
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Historia Clínica (Set)")
    public ResponseEntity<String> actualizarHistoria(@RequestBody HistoriaClinicaDTO historiaDTO) {
        HistoriaClinica existente = hcS.listId(historiaDTO.getIdHistoria());
        if (existente.getIdHistoria() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro de historia no encontrado.");
        }

        ModelMapper mapper = new ModelMapper();
        HistoriaClinica historia = mapper.map(historiaDTO, HistoriaClinica.class);

        // Asignar FKs
        Usuario usuario = uS.listId(historiaDTO.getIdUsuario());
        historia.setUsuario(usuario);
        if (historiaDTO.getIdExamen() > 0) {
            ExamenMedico examen = emS.listId(historiaDTO.getIdExamen());
            if(examen.getIdExamen() != 0) historia.setExamenMedico(examen);
        }
        if (historiaDTO.getIdMedicamento() > 0) {
            Medicamento med = mS.listId(historiaDTO.getIdMedicamento());
            if(med.getIdMedicamento() != 0) historia.setMedicamento(med);
        }

        hcS.insert(historia);
        return ResponseEntity.ok("Historia clínica actualizada con éxito.");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Registro de Historia Clínica")
    public ResponseEntity<String> eliminarHistoria(@PathVariable("id") int id) {
        HistoriaClinica existente = hcS.listId(id);
        if (existente.getIdHistoria() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro de historia no encontrado.");
        }
        hcS.delete(id);
        return ResponseEntity.ok("Registro de historia eliminado exitosamente.");
    }
}
