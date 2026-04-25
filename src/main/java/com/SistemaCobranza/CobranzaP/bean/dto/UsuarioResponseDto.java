package com.SistemaCobranza.CobranzaP.bean.dto;

import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class UsuarioResponseDto {
    private Integer idUsuario;      
    private String username;
    private String password;
    private String rol;
    private String nombreCompleto;
    private Boolean activo;
}