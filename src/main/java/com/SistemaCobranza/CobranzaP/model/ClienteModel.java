package com.SistemaCobranza.CobranzaP.model;

import com.SistemaCobranza.CobranzaP.UseCase.ApiPeruUseCase;
import com.SistemaCobranza.CobranzaP.UseCase.ClienteUseCase;
import com.SistemaCobranza.CobranzaP.bean.dto.ApiDni;
import com.SistemaCobranza.CobranzaP.bean.dto.ApiRuc;
import com.SistemaCobranza.CobranzaP.bean.dto.ClienteRequestDto;   // ← entrada
import com.SistemaCobranza.CobranzaP.bean.dto.ClienteResponseDto;  // ← salida
import com.SistemaCobranza.CobranzaP.bean.entity.Cliente;
import com.SistemaCobranza.CobranzaP.persistence.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteModel implements ClienteUseCase {

    private final ClienteRepository clienteRepository;
    private final ApiPeruUseCase apiPeruUseCase;
    private final ModelMapper modelMapper;

    @Override
    public ClienteResponseDto registrarDesdeRuc(String ruc, ClienteRequestDto dto) {  // ← RequestDto
        ApiRuc response = apiPeruUseCase.consultarRuc(ruc);

        Cliente cliente = modelMapper.map(dto, Cliente.class);

        cliente.setTipoDocumento("RUC");
        cliente.setNumeroDocumento(response.getRuc());
        cliente.setNombre(response.getRazonSocial());
        cliente.setDireccion(response.getDireccion());

        Cliente guardado = clienteRepository.save(cliente);
        return modelMapper.map(guardado, ClienteResponseDto.class);
    }

    @Override
    public ClienteResponseDto registrarDesdeDni(String dni, ClienteRequestDto dto) {  // ← RequestDto
        ApiDni response = apiPeruUseCase.consultarDni(dni);
        String nombreCompleto = response.getNombres() + " "
                + response.getApellidoPaterno() + " "
                + response.getApellidoMaterno();

        Cliente cliente = modelMapper.map(dto, Cliente.class);

        cliente.setTipoDocumento("DNI");
        cliente.setNumeroDocumento(response.getDni());
        cliente.setNombre(nombreCompleto);

        Cliente guardado = clienteRepository.save(cliente);
        return modelMapper.map(guardado, ClienteResponseDto.class);
    }

    @Override
    public ClienteResponseDto registrarManual(ClienteRequestDto dto) {  // ← RequestDto
        Cliente cliente = modelMapper.map(dto, Cliente.class);

        Cliente guardado = clienteRepository.save(cliente);
        return modelMapper.map(guardado, ClienteResponseDto.class);
    }

    @Override
    public ClienteResponseDto buscarPorId(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado: " + id));
        return modelMapper.map(cliente, ClienteResponseDto.class);
    }

    @Override
    public List<ClienteResponseDto> listarTodos() {
        return clienteRepository.findAll()
                .stream()
                .map(c -> modelMapper.map(c, ClienteResponseDto.class))
                .collect(Collectors.toList());
    }
}