package com.SistemaCobranza.CobranzaP.UseCase;

import com.SistemaCobranza.CobranzaP.bean.dto.UsuarioRequestDto;

import com.SistemaCobranza.CobranzaP.bean.dto.UsuarioResponseDto;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public interface UsuarioUseCase {
    UsuarioResponseDto registrar(UsuarioRequestDto dto);        
    UsuarioResponseDto buscarPorId(Integer id);          
    List<UsuarioResponseDto> listarTodos();             
    UsuarioResponseDto actualizarRol(Integer id, String rol);
    void desactivar(Integer id);                
}