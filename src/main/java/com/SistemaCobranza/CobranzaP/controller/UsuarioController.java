package com.SistemaCobranza.CobranzaP.controller;

import com.SistemaCobranza.CobranzaP.UseCase.UsuarioUseCase;
import com.SistemaCobranza.CobranzaP.bean.dto.UsuarioRequestDto;   // ← entrada
import com.SistemaCobranza.CobranzaP.bean.dto.UsuarioResponseDto;  // ← salida
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UsuarioController implements Serializable {

    private static final long serialVersionUID = 1L;
    private final UsuarioUseCase usuarioUseCase;

    @PostMapping
    public ResponseEntity<UsuarioResponseDto> registrar(@RequestBody UsuarioRequestDto dto) {  // ← RequestDto
        return new ResponseEntity<>(usuarioUseCase.registrar(dto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDto>> listarTodos() {
        return ResponseEntity.ok(usuarioUseCase.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDto> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(usuarioUseCase.buscarPorId(id));
    }

    @PatchMapping("/{id}/rol")
    public ResponseEntity<UsuarioResponseDto> actualizarRol(
            @PathVariable Integer id,
            @RequestParam String rol) {
        return ResponseEntity.ok(usuarioUseCase.actualizarRol(id, rol));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivar(@PathVariable Integer id) {
        usuarioUseCase.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}