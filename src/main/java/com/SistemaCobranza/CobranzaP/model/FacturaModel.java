package com.SistemaCobranza.CobranzaP.model;

import com.SistemaCobranza.CobranzaP.UseCase.FacturaUseCase;
import com.SistemaCobranza.CobranzaP.bean.dto.FacturaRequestDto;   // ← entrada
import com.SistemaCobranza.CobranzaP.bean.dto.FacturaResponseDto;  // ← salida
import com.SistemaCobranza.CobranzaP.bean.entity.*;
import com.SistemaCobranza.CobranzaP.persistence.*;
import com.SistemaCobranza.CobranzaP.util.FacturaCalculator;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FacturaModel implements FacturaUseCase {

    private final FacturaRepository facturaRepository;
    private final ClienteRepository clienteRepository;
    private final UsuarioRepository usuarioRepository;
    private final ModelMapper modelMapper;
    private final FacturaCalculator facturaCalculator;

    @Override
    @Transactional
    public FacturaResponseDto registrar(FacturaRequestDto dto) {          // ← RequestDto
        Cliente cliente = clienteRepository.findById(dto.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Factura factura = modelMapper.map(dto, Factura.class);
        factura.setCliente(cliente);
        factura.setUsuario(usuario);
        factura.setEstado(EstadoFactura.PENDIENTE);

        facturaCalculator.calcularFinanzas(factura);

        Factura guardada = facturaRepository.save(factura);
        return modelMapper.map(guardada, FacturaResponseDto.class);
    }

    // ── El resto no cambia, solo reciben Integer o EstadoFactura, no DTOs ──

    private Factura obtenerEntidadCalculadaPorId(Integer id) {
        Factura f = facturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Factura no encontrada"));
        facturaCalculator.calcularFinanzas(f);
        actualizarEstadoVencida(f);
        return f;
    }

    @Override
    public FacturaResponseDto buscarPorId(Integer id) {
        return modelMapper.map(obtenerEntidadCalculadaPorId(id), FacturaResponseDto.class);
    }

    @Override
    @Transactional
    public FacturaResponseDto anular(Integer id, String motivo) {
        Factura f = obtenerEntidadCalculadaPorId(id);
        if (f.getEstado() == EstadoFactura.PAGADA)
            throw new RuntimeException("No se puede anular una factura pagada");
        f.anular(motivo);
        facturaCalculator.calcularFinanzas(f);
        return modelMapper.map(facturaRepository.save(f), FacturaResponseDto.class);
    }

    @Override
    @Transactional
    public FacturaResponseDto cambiarEstado(Integer id, EstadoFactura estado) {
        Factura f = obtenerEntidadCalculadaPorId(id);
        if (f.getEstado() == EstadoFactura.ANULADA)
            throw new RuntimeException("Factura anulada no se puede modificar");
        f.setEstado(estado);
        facturaCalculator.calcularFinanzas(f);
        return modelMapper.map(facturaRepository.save(f), FacturaResponseDto.class);
    }

    @Override
    public List<FacturaResponseDto> listarPorCliente(Integer idCliente) {
        return facturaRepository.findByClienteIdCliente(idCliente).stream()
                .peek(facturaCalculator::calcularFinanzas)
                .map(f -> modelMapper.map(f, FacturaResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<FacturaResponseDto> listarVencidas() {
        return facturaRepository.findByEstado(EstadoFactura.VENCIDA).stream()
                .peek(facturaCalculator::calcularFinanzas)
                .map(f -> modelMapper.map(f, FacturaResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<FacturaResponseDto> listarPorEstado(EstadoFactura estado) {
        return facturaRepository.findByEstado(estado).stream()
                .peek(facturaCalculator::calcularFinanzas)
                .map(f -> modelMapper.map(f, FacturaResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public Long diasHastaVencimiento(Integer idFactura) {
        Factura f = obtenerEntidadCalculadaPorId(idFactura);
        return ChronoUnit.DAYS.between(LocalDate.now(), f.getFechaVencimiento());
    }

    @Transactional
    public void actualizarEstadoVencida(Factura f) {
        if (f.getEstado() != EstadoFactura.PAGADA &&
            f.getEstado() != EstadoFactura.ANULADA &&
            f.getFechaVencimiento().isBefore(LocalDate.now())) {
            f.setEstado(EstadoFactura.VENCIDA);
            facturaCalculator.calcularFinanzas(f);
            facturaRepository.save(f);
        }
    }
}