package com.SistemaCobranza.CobranzaP.model;

import com.SistemaCobranza.CobranzaP.UseCase.UsuarioUseCase;
import com.SistemaCobranza.CobranzaP.bean.dto.UsuarioRequestDto;   // ← entrada
import com.SistemaCobranza.CobranzaP.bean.dto.UsuarioResponseDto;  // ← salida
import com.SistemaCobranza.CobranzaP.bean.entity.Usuario;
import com.SistemaCobranza.CobranzaP.persistence.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioModel implements UsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final ModelMapper modelMapper;

    @Override
    public UsuarioResponseDto registrar(UsuarioRequestDto dto) {          // ← RequestDto
        Usuario usuario = modelMapper.map(dto, Usuario.class);
        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));   // ← password viene del Request
        usuario.setActivo(true);
        Usuario guardado = usuarioRepository.save(usuario);
        return modelMapper.map(guardado, UsuarioResponseDto.class);
    }

    @Override
    public UsuarioResponseDto buscarPorId(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + id));
        return modelMapper.map(usuario, UsuarioResponseDto.class);
    }

    @Override
    public List<UsuarioResponseDto> listarTodos() {
        return usuarioRepository.findAll()
                .stream()
                .map(u -> modelMapper.map(u, UsuarioResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public UsuarioResponseDto actualizarRol(Integer id, String rol) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + id));
        usuario.setRol(rol);
        Usuario guardado = usuarioRepository.save(usuario);
        return modelMapper.map(guardado, UsuarioResponseDto.class);
    }

    @Override
    public void desactivar(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + id));
        usuario.setActivo(false);
        usuarioRepository.save(usuario);
    }
}