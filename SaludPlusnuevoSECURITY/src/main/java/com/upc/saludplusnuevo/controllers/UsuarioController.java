package com.upc.saludplusnuevo.controllers;

import com.upc.saludplusnuevo.Dtos.UsuarioComunidadCountDTO;
import com.upc.saludplusnuevo.Dtos.UsuarioDTO;
import com.upc.saludplusnuevo.Entities.Usuario;
import com.upc.saludplusnuevo.serviceinterfaces.IUsuarioService;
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
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*") // Mejor ser específico
@Tag(name = "Gestión de Usuarios", description = "Endpoints para registrar y administrar usuarios")
public class UsuarioController {

    @Autowired
    private IUsuarioService uS;

    @PostMapping
    @Operation(summary = "Registrar Nuevo Usuario")
    public ResponseEntity<String> registrarUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        ModelMapper mapper = new ModelMapper();
        Usuario usuario = mapper.map(usuarioDTO, Usuario.class);
        uS.insert(usuario);
        return ResponseEntity.ok("Usuario registrado con exito");
    }

    @GetMapping
    @Operation(summary = "Listar todos los Usuarios")
    public ResponseEntity<?> listarUsuarios() {
        List<String[]> lista = uS.list();
        List<UsuarioDTO> listaDTO = new ArrayList<>();

        if (lista.isEmpty()) {
            return ResponseEntity.ok("No existen usuarios registrados");
        }

        // Mapeo manual (Esto funciona bien con tu Repository actual)
        for (String[] data : lista) {
            UsuarioDTO dto = new UsuarioDTO();
            dto.setIdUsuario(Integer.parseInt(data[0]));
            dto.setNombre(data[1]);
            dto.setDni(data[2]);
            dto.setCorreo(data[3]);
            dto.setTelefono(data[4]);
            dto.setDireccion(data[5]);
            dto.setComunidad(data[6]);
            dto.setUsername(data[7]);
            // Password no se suele devolver por seguridad
            listaDTO.add(dto);
        }
        return ResponseEntity.ok(listaDTO);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar Usuario por ID")
    public ResponseEntity<UsuarioDTO> listarId(@PathVariable("id") int id) {
        Usuario u = uS.listId(id);

        if (u.getIdUsuario() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }

        // 👇 MAPEO MANUAL (Mucho más seguro que ModelMapper para evitar el error 500)
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(u.getIdUsuario());
        dto.setNombre(u.getNombre());
        dto.setDni(u.getDni());
        dto.setCorreo(u.getCorreo());
        dto.setTelefono(u.getTelefono());
        dto.setDireccion(u.getDireccion());
        dto.setComunidad(u.getComunidad());
        dto.setUsername(u.getUsername());
        dto.setPassword(u.getPassword()); // Opcional, usualmente no se envía

        return ResponseEntity.ok(dto);
    }

    // 👇 FALTABA ESTE: ACTUALIZAR (Para guardar cambios)
    @PutMapping
    @Operation(summary = "Actualizar Usuario")
    public ResponseEntity<String> actualizar(@RequestBody UsuarioDTO dto) {
        // 1. Verificar si existe
        Usuario existe = uS.listId(dto.getIdUsuario());
        if (existe.getIdUsuario() == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }

        // 2. Mapear y Actualizar
        ModelMapper m = new ModelMapper();
        Usuario u = m.map(dto, Usuario.class);

        // Importante: Mantener la contraseña si no se envía una nueva,
        // o manejar roles si los tienes. Por ahora, actualización simple:
        uS.insert(u); // .save() en JPA sirve para insertar y actualizar

        return ResponseEntity.ok("Usuario actualizado correctamente");
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable("id") int id) {
        uS.delete(id);
    }

    @GetMapping("/reporte/comunidad")
    @Operation(summary = "Contar Usuarios por Comunidad")
    public ResponseEntity<?> contarUsuariosPorComunidad(@RequestParam String comunidad) {
        List<String[]> resultado = uS.contarPorComunidad(comunidad);
        List<UsuarioComunidadCountDTO> listaCount = new ArrayList<>();

        if (resultado.isEmpty() || Integer.parseInt(resultado.get(0)[0]) == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existen usuarios en esa comunidad");
        }

        for (String[] data : resultado) {
            UsuarioComunidadCountDTO dto = new UsuarioComunidadCountDTO();
            dto.setCantidadUsuarios(Integer.parseInt(data[0]));
            listaCount.add(dto);
        }
        return ResponseEntity.ok(listaCount);
    }
}