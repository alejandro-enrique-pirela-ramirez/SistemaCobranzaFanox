package com.SistemaCobranza.CobranzaP.controller;

import com.SistemaCobranza.CobranzaP.UseCase.AbonoUseCase;
import com.SistemaCobranza.CobranzaP.bean.dto.AbonoRequestDto;   // ← entrada
import com.SistemaCobranza.CobranzaP.bean.dto.AbonoResponseDto;  // ← salida
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.Serializable;
import java.util.List;

@RestController
@RequestMapping("/api/abonos")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AbonoController implements Serializable {

    private static final long serialVersionUID = 1L;
    private final AbonoUseCase abonoUseCase;

    @PostMapping
    public ResponseEntity<AbonoResponseDto> registrar(@RequestBody AbonoRequestDto dto) {  // ← RequestDto
        return new ResponseEntity<>(abonoUseCase.registrar(dto), HttpStatus.CREATED);
    }

    @GetMapping("/factura/{idFactura}")
    public ResponseEntity<List<AbonoResponseDto>> listarPorFactura(@PathVariable Integer idFactura) {
        return ResponseEntity.ok(abonoUseCase.listarPorFactura(idFactura));
    }
}