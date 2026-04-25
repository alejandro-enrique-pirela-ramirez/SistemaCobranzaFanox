package com.SistemaCobranza.CobranzaP.bean.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor
public class ApiRuc {
    private String ruc;

    @JsonProperty("razonSocial") 
    private String razonSocial;

    private String direccion;
    private String estado;
    private String condicion;
    private String distrito;
    private String provincia;
    private String departamento;
}