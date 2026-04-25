package com.SistemaCobranza.CobranzaP.UseCase;

import com.SistemaCobranza.CobranzaP.bean.dto.FacturaRequestDto;

import com.SistemaCobranza.CobranzaP.bean.dto.FacturaResponseDto;
import com.SistemaCobranza.CobranzaP.bean.entity.EstadoFactura;
import java.util.List;

public interface FacturaUseCase {

    FacturaResponseDto registrar(FacturaRequestDto dto);

    FacturaResponseDto buscarPorId(Integer id);

    FacturaResponseDto anular(Integer id, String motivo);

    FacturaResponseDto cambiarEstado(Integer id, EstadoFactura estado); 

    List<FacturaResponseDto> listarPorCliente(Integer idCliente);

    List<FacturaResponseDto> listarVencidas();

    List<FacturaResponseDto> listarPorEstado(EstadoFactura estado);

    Long diasHastaVencimiento(Integer idFactura);
}