package com.SistemaCobranza.CobranzaP.bean.dto;

import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class UsuarioRequestDto {
    private String username;
    private String password;
    private String rol;
    private String nombreCompleto;
}