package com.dylan.cruz.usuarios.controller;

import com.dylan.cruz.usuarios.dto.UsuarioPatchDTO;
import com.dylan.cruz.usuarios.dto.UsuarioRequestDTO;
import com.dylan.cruz.usuarios.dto.UsuarioResponseDTO;
import com.dylan.cruz.usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

import java.util.UUID;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    // GET - Listar todos los usuarios con paginación
    @GetMapping
    public ResponseEntity<Page<UsuarioResponseDTO>> listarTodos(
            @PageableDefault(size = 10, page = 0) Pageable pageable) {
        return ResponseEntity.ok(usuarioService.listarTodos(pageable));
    }

    // GET - Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> obtenerPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(usuarioService.obtenerPorId(id));
    }

    // GET - Buscar por nombre o email con paginación
    @GetMapping("/buscar")
    public ResponseEntity<Page<UsuarioResponseDTO>> buscarPorNombreOEmail(
            @RequestParam String keyword,
            @PageableDefault(size = 10, page = 0) Pageable pageable) {
        return ResponseEntity.ok(usuarioService.buscarPorNombreOEmail(keyword, pageable));
    }

    // POST - Crear un nuevo usuario
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> crear(
            @Valid @RequestBody UsuarioRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.crear(dto));
    }

    // PUT - Actualizar un usuario completo
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> actualizar(
            @PathVariable UUID id,
            @Valid @RequestBody UsuarioRequestDTO dto) {
        return ResponseEntity.ok(usuarioService.actualizar(id, dto));
    }

    // DELETE - Eliminar un usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // PATCH - Actualizar parcialmente un usuario
    @PatchMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> actualizarParcial(
            @PathVariable UUID id,
            @Valid @RequestBody UsuarioPatchDTO dto) {
        return ResponseEntity.ok(usuarioService.actualizarParcial(id, dto));
    }
}
