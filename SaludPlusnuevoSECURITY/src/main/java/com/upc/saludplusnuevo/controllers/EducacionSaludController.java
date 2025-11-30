package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.EducacionSaludDTO;
import com.upc.saludplusnuevo.Entities.EducacionSalud;
import com.upc.saludplusnuevo.serviceinterfaces.IEducacionSaludService;
import io.swagger.v3.oas.annotations.Operation;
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
@RequestMapping("/educacion-salud")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Educación", description = "Endpoints para Educación en Salud")
public class EducacionSaludController {

    @Autowired
    private IEducacionSaludService esS;

    @PostMapping
    @Operation(summary = "Crear Artículo de Salud")
    public ResponseEntity<String> registrarArticulo(@RequestBody EducacionSaludDTO eduDTO) {
        ModelMapper mapper = new ModelMapper();
        EducacionSalud articulo = mapper.map(eduDTO, EducacionSalud.class);
        articulo.setFechaPublicacion(LocalDate.now());
        esS.insert(articulo);
        return ResponseEntity.ok("Artículo registrado con exito con el ID " + articulo.getIdEdu());
    }

    @GetMapping
    @Operation(summary = "Listar Artículos de Salud (Público)")
    public ResponseEntity<?> listarArticulos() {
        List<String[]> lista = esS.list();
        List<EducacionSaludDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen artículos registrados");
        }
        for (String[] data : lista) {
            EducacionSaludDTO dto = new EducacionSaludDTO();
            dto.setIdEdu(Integer.parseInt(data[0]));
            dto.setTipo(data[1]);
            dto.setTitulo(data[2]);
            dto.setDescripcion(data[3]);
            if (data[4] != null) dto.setFechaPublicacion(LocalDate.parse(data[4]));
            dto.setIdOrganizacion(Integer.parseInt(data[5]));
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Artículo (Set)")
    public ResponseEntity<String> actualizarArticulo(@RequestBody EducacionSaludDTO eduDTO) {
        EducacionSalud existente = esS.listId(eduDTO.getIdEdu());
        if (existente.getIdEdu() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Artículo no encontrado.");
        }
        ModelMapper mapper = new ModelMapper();
        EducacionSalud articulo = mapper.map(eduDTO, EducacionSalud.class);
        // Mantiene la fecha de publicación original si no se envía una nueva
        if (articulo.getFechaPublicacion() == null) {
            articulo.setFechaPublicacion(existente.getFechaPublicacion());
        }
        esS.insert(articulo);
        return ResponseEntity.ok("Artículo actualizado con éxito.");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Artículo")
    public ResponseEntity<String> eliminarArticulo(@PathVariable("id") int id) {
        EducacionSalud existente = esS.listId(id);
        if (existente.getIdEdu() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Artículo no encontrado.");
        }
        esS.delete(id);
        return ResponseEntity.ok("Artículo eliminado exitosamente.");
    }
}
