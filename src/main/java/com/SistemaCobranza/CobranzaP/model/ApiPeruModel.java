package com.SistemaCobranza.CobranzaP.model;

import com.SistemaCobranza.CobranzaP.bean.dto.ApiDni;
import com.SistemaCobranza.CobranzaP.bean.dto.ApiRuc;
import com.SistemaCobranza.CobranzaP.UseCase.ApiPeruUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class ApiPeruModel implements ApiPeruUseCase {

    private final RestTemplate restTemplate;

    @Value("${apisperu.token}")
    private String token;

    private static final String BASE_URL = "https://dniruc.apisperu.com/api/v1";

    @Override
    public ApiRuc consultarRuc(String ruc) {
        String url = BASE_URL + "/ruc/" + ruc + "?token=" + token;
        return restTemplate.getForObject(url, ApiRuc.class);
    }

    @Override
    public ApiDni consultarDni(String dni) {
        String url = BASE_URL + "/dni/" + dni + "?token=" + token;
        return restTemplate.getForObject(url, ApiDni.class);
    }
}