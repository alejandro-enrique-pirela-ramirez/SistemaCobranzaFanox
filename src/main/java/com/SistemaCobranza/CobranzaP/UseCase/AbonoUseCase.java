package com.SistemaCobranza.CobranzaP.UseCase;

import com.SistemaCobranza.CobranzaP.bean.dto.AbonoRequestDto;
import com.SistemaCobranza.CobranzaP.bean.dto.AbonoResponseDto;
import java.util.List;

public interface AbonoUseCase {
    AbonoResponseDto registrar(AbonoRequestDto dto);         // ← RequestDto
    List<AbonoResponseDto> listarPorFactura(Integer idFactura);
}