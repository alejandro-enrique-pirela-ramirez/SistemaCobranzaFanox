package com.SistemaCobranza.CobranzaP.UseCase;

import org.springframework.stereotype.Component;

import com.SistemaCobranza.CobranzaP.bean.dto.ApiDni;
import com.SistemaCobranza.CobranzaP.bean.dto.ApiRuc;

@Component
public interface ApiPeruUseCase {
    ApiRuc consultarRuc(String ruc);
    ApiDni consultarDni(String dni);
}