package com.SistemaCobranza.CobranzaP.controller;

import com.SistemaCobranza.CobranzaP.UseCase.FacturaUseCase;
import com.SistemaCobranza.CobranzaP.bean.dto.FacturaRequestDto;   // ← entrada
import com.SistemaCobranza.CobranzaP.bean.dto.FacturaResponseDto;  // ← salida
import com.SistemaCobranza.CobranzaP.bean.entity.EstadoFactura;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class FacturaController implements Serializable {

    private static final long serialVersionUID = 1L;
    private final FacturaUseCase facturaUseCase;

    @PostMapping
    public ResponseEntity<FacturaResponseDto> registrar(@RequestBody FacturaRequestDto dto) {  // ← RequestDto
        return new ResponseEntity<>(facturaUseCase.registrar(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacturaResponseDto> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(facturaUseCase.buscarPorId(id));
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<FacturaResponseDto> anular(
            @PathVariable Integer id,
            @RequestParam String motivo) {
        return ResponseEntity.ok(facturaUseCase.anular(id, motivo));
    }

    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<List<FacturaResponseDto>> listarPorCliente(@PathVariable Integer idCliente) {
        return ResponseEntity.ok(facturaUseCase.listarPorCliente(idCliente));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<FacturaResponseDto>> listarPorEstado(@PathVariable EstadoFactura estado) {
        return ResponseEntity.ok(facturaUseCase.listarPorEstado(estado));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<FacturaResponseDto> cambiarEstado(
            @PathVariable Integer id,
            @RequestParam EstadoFactura estado) {
        return ResponseEntity.ok(facturaUseCase.cambiarEstado(id, estado));
    }

    @GetMapping("/vencidas")
    public ResponseEntity<List<FacturaResponseDto>> listarVencidas() {
        return ResponseEntity.ok(facturaUseCase.listarVencidas());
    }
}