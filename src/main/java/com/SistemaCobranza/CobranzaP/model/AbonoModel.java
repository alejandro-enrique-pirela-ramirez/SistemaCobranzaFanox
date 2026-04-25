package com.SistemaCobranza.CobranzaP.model;

import com.SistemaCobranza.CobranzaP.UseCase.AbonoUseCase;
import com.SistemaCobranza.CobranzaP.bean.dto.AbonoRequestDto;
import com.SistemaCobranza.CobranzaP.bean.dto.AbonoResponseDto;
import com.SistemaCobranza.CobranzaP.bean.entity.*;
import com.SistemaCobranza.CobranzaP.persistence.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AbonoModel implements AbonoUseCase {

    private final AbonoRepository abonoRepository;
    private final FacturaRepository facturaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public AbonoResponseDto registrar(AbonoRequestDto dto) {
        Factura f = facturaRepository.findById(dto.getIdFactura())
                .orElseThrow(() -> new RuntimeException("Factura no encontrada"));
        Usuario u = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (f.getEstado() == EstadoFactura.PAGADA)
            throw new RuntimeException("Factura ya pagada");
        if (f.getEstado() == EstadoFactura.ANULADA)
            throw new RuntimeException("Factura anulada");
        if (dto.getMonto() <= 0)
            throw new RuntimeException("Monto inválido");
        if (dto.getMonto() > f.getSaldo())
            throw new RuntimeException("Excede saldo");

        double nuevoSaldo = f.getSaldo() - dto.getMonto();
        f.setSaldo(nuevoSaldo);
        f.setEstado(Math.abs(nuevoSaldo) < 0.01 ? EstadoFactura.PAGADA : EstadoFactura.ABONADA);
        if (Math.abs(nuevoSaldo) < 0.01) f.setSaldo(0.0);
        facturaRepository.save(f);

        Abono abono = Abono.builder()
                .monto(dto.getMonto())
                .fechaAbono(dto.getFechaAbono())
                .metodoPago(dto.getMetodoPago())
                .observacion(dto.getObservacion())
                .saldoRestante(nuevoSaldo)
                .factura(f)
                .usuario(u)
                .build();

        return modelMapper.map(abonoRepository.save(abono), AbonoResponseDto.class);
    }

    @Override
    public List<AbonoResponseDto> listarPorFactura(Integer idFactura) {  // ← faltaba este método
        return abonoRepository.findByFacturaIdFactura(idFactura)
                .stream()
                .map(a -> modelMapper.map(a, AbonoResponseDto.class))
                .collect(Collectors.toList());
    }
}  // ← un solo cierre de clase