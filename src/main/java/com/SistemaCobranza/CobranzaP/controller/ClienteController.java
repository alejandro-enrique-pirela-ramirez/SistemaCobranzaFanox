package com.SistemaCobranza.CobranzaP.controller;

import com.SistemaCobranza.CobranzaP.UseCase.ClienteUseCase;
import com.SistemaCobranza.CobranzaP.bean.dto.ClienteRequestDto;
import com.SistemaCobranza.CobranzaP.bean.dto.ClienteResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ClienteController implements Serializable {

    private static final long serialVersionUID = 1L;

    private final ClienteUseCase clienteUseCase;

    @PostMapping("/registrar-ruc/{ruc}")
    public ResponseEntity<ClienteResponseDto> registrarRuc(
            @PathVariable String ruc,
            @RequestBody ClienteRequestDto dto) {
        return ResponseEntity.ok(clienteUseCase.registrarDesdeRuc(ruc, dto));
    }

    @PostMapping("/registrar-manual")
    public ResponseEntity<ClienteResponseDto> registrarManual(
            @RequestBody ClienteRequestDto dto) {
        return ResponseEntity.ok(clienteUseCase.registrarManual(dto));
    }

    @PostMapping("/registrar-dni/{dni}")
    public ResponseEntity<ClienteResponseDto> registrarDni(
            @PathVariable String dni,
            @RequestBody ClienteRequestDto dto) {
        return ResponseEntity.ok(clienteUseCase.registrarDesdeDni(dni, dto));
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDto>> listarTodos() {
        return ResponseEntity.ok(clienteUseCase.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDto> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(clienteUseCase.buscarPorId(id));
    }
}