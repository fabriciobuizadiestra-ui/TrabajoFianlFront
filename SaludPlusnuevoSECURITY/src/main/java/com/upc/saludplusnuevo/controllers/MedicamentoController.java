package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.HistoriaClinicaDTO;
import com.upc.saludplusnuevo.Dtos.MedicamentoDTO;
import com.upc.saludplusnuevo.Entities.CitaMedica;
import com.upc.saludplusnuevo.Entities.Medicamento;
import com.upc.saludplusnuevo.serviceinterfaces.ICitaMedicaService;
import com.upc.saludplusnuevo.serviceinterfaces.IMedicamentoService;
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

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/medicamentos")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Medicamentos", description = "Endpoints para Medicamentos")
@SecurityRequirement(name = "Bearer Authentication")
public class MedicamentoController {

    @Autowired
    private IMedicamentoService mS;

    @Autowired
    private ICitaMedicaService cmS;

    @GetMapping
    @PreAuthorize("hasAuthority('PACIENTE')")
    public List<MedicamentoDTO> list() {
        return mS.list().stream().map(x -> {
            ModelMapper m = new ModelMapper();
            return m.map(x, MedicamentoDTO.class);
        }).collect(Collectors.toList());
    }

    @GetMapping
    @Operation(summary = "Listar todos los Medicamentos")
    public ResponseEntity<List<MedicamentoDTO>> listar() {
        List<Medicamento> lista = mS.list();
        List<MedicamentoDTO> listaDTO = new ArrayList<>();
        ModelMapper mapper = new ModelMapper();

        for (Medicamento m : lista) {
            MedicamentoDTO dto = mapper.map(m, MedicamentoDTO.class);

            if(m.getCitaMedica() != null) {
                dto.setIdCita(m.getCitaMedica().getIdCita());
            }

            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    // 👇 2. NUEVO: BUSCAR POR NOMBRE (Para el buscador)
    @GetMapping("/busquedas")
    @Operation(summary = "Buscar medicamentos por nombre")
    public ResponseEntity<List<MedicamentoDTO>> buscar(@RequestParam String nombre) {
        List<Medicamento> lista = mS.buscarPorNombre(nombre);
        List<MedicamentoDTO> listaDTO = new ArrayList<>();
        ModelMapper mapper = new ModelMapper();

        for (Medicamento m : lista) {
            listaDTO.add(mapper.map(m, MedicamentoDTO.class));
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PostMapping
    @Operation(summary = "Registrar Medicamento")
    public ResponseEntity<String> registrarMedicamento(@RequestBody MedicamentoDTO medDTO) {
        ModelMapper mapper = new ModelMapper();
        Medicamento medicamento = mapper.map(medDTO, Medicamento.class);
        CitaMedica cita = cmS.listId(medDTO.getIdCita());
        if (cita.getIdCita() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cita no encontrada.");
        }
        medicamento.setCitaMedica(cita);
        mS.insert(medicamento);
        return ResponseEntity.ok("Medicamento registrado con exito con el ID " + medicamento.getIdMedicamento());
    }

    @GetMapping("/porcita/{idCita}")
    @Operation(summary = "Listar Medicamentos por Cita")
    public ResponseEntity<?> listarMedicamentosPorCita(@PathVariable("idCita") int idCita) {
        List<String[]> lista = mS.findByCitaMedicaIdCita(idCita);
        List<MedicamentoDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen medicamentos para esta cita");
        }
        for (String[] data : lista) {
            MedicamentoDTO dto = new MedicamentoDTO();
            dto.setIdMedicamento(Integer.parseInt(data[0]));
            dto.setNombre(data[1]);
            dto.setDosis(data[2]);
            dto.setFrecuencia(data[3]);
            dto.setDuracion(data[4]);
            dto.setIdCita(Integer.parseInt(data[5]));
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Medicamento (Set)")
    public ResponseEntity<String> actualizarMedicamento(@RequestBody MedicamentoDTO medDTO) {
        Medicamento existente = mS.listId(medDTO.getIdMedicamento());
        if (existente.getIdMedicamento() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Medicamento no encontrado.");
        }
        ModelMapper mapper = new ModelMapper();
        Medicamento medicamento = mapper.map(medDTO, Medicamento.class);
        medicamento.setCitaMedica(existente.getCitaMedica());
        mS.insert(medicamento);
        return ResponseEntity.ok("Medicamento actualizado con éxito.");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Medicamento")
    public ResponseEntity<String> eliminarMedicamento(@PathVariable("id") int id) {
        Medicamento existente = mS.listId(id);
        if (existente.getIdMedicamento() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Medicamento no encontrado.");
        }
        mS.delete(id);
        return ResponseEntity.ok("Medicamento eliminado exitosamente.");
    }
}
