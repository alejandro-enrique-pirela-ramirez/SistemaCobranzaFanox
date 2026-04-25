package com.SistemaCobranza.CobranzaP.bean.dto;

import lombok.*;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClienteResponseDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer idCliente;
    private String tipoDocumento;
    private String numeroDocumento;
    private String nombre;       
    private String direccion;
    private String correo;
    private String telefono;
}