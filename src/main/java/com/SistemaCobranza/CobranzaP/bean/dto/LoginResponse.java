package com.SistemaCobranza.CobranzaP.bean.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String username;
    private String rol;
    private String nombreCompleto;
    private Integer idUsuario;
}