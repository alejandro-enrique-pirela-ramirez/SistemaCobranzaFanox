package com.SistemaCobranza.CobranzaP.UseCase;

import com.SistemaCobranza.CobranzaP.bean.dto.ClienteRequestDto;
	
import com.SistemaCobranza.CobranzaP.bean.dto.ClienteResponseDto;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public interface ClienteUseCase {
    ClienteResponseDto registrarDesdeRuc(String ruc, ClienteRequestDto dto);
    ClienteResponseDto registrarDesdeDni(String dni, ClienteRequestDto dto);
    
    ClienteResponseDto buscarPorId(Integer id);
    List<ClienteResponseDto> listarTodos();
	ClienteResponseDto registrarManual(ClienteRequestDto dto);    
}