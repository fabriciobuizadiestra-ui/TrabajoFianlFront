package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.RoleDTO;
import com.upc.saludplusnuevo.Entities.Role;
import com.upc.saludplusnuevo.serviceinterfaces.IRoleService;
import io.swagger.v3.oas.annotations.Operation;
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
@RequestMapping("/roles")
@CrossOrigin(origins = "*")
@Tag(name = "Gestión de Roles", description = "Endpoints para administrar Roles")
public class RoleController {

    @Autowired
    private IRoleService rS;

    @PostMapping
    @Operation(summary = "Crear Rol")
    public ResponseEntity<String> registrarRol(@RequestBody RoleDTO roleDTO) {
        ModelMapper mapper = new ModelMapper();
        Role role = mapper.map(roleDTO, Role.class);
        rS.insert(role);
        return ResponseEntity.ok("Rol registrado con exito con el ID " + role.getId());
    }

    @GetMapping
    @Operation(summary = "Listar Roles")
    public ResponseEntity<?> listarRoles() {
        List<String[]> lista = rS.list();
        List<RoleDTO> listaDTO = new ArrayList<>();
        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen roles registrados");
        }
        for (String[] data : lista) {
            RoleDTO dto = new RoleDTO();
            dto.setIdRol(Integer.parseInt(data[0]));
            dto.setNombre(data[1]);
            dto.setDescripcion(data[2]);
            dto.setActivo(Boolean.parseBoolean(data[3]));
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @PutMapping
    @Operation(summary = "Actualizar Rol (Set)")
    public ResponseEntity<String> actualizarRol(@RequestBody RoleDTO roleDTO) {
        Role existente = rS.listId(roleDTO.getIdRol());
        if (existente.getId() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rol no encontrado.");
        }
        ModelMapper mapper = new ModelMapper();
        Role role = mapper.map(roleDTO, Role.class);
        rS.insert(role); // save() actualiza si el ID ya existe
        return ResponseEntity.ok("Rol actualizado con éxito.");
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Rol")
    public ResponseEntity<String> eliminarRol(@PathVariable("id") int id) {
        Role existente = rS.listId(id);
        if (existente.getId() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rol no encontrado.");
        }
        rS.delete(id);
        return ResponseEntity.ok("Rol eliminado exitosamente.");
    }
}
