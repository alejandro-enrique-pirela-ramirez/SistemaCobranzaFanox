package com.SistemaCobranza.CobranzaP.bean.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data @AllArgsConstructor @NoArgsConstructor
public class ApiDni {
    private String dni;
    private String nombres;

    
    @JsonProperty("apellidoPaterno")
    private String apellidoPaterno;

    @JsonProperty("apellidoMaterno")
    private String apellidoMaterno;
    
  
    private String codVerifica;
}