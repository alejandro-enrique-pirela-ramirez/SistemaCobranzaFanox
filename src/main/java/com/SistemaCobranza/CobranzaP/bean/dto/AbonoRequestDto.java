package com.SistemaCobranza.CobranzaP.bean.dto;

import lombok.*;
import java.time.LocalDate;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class AbonoRequestDto {
    private Integer idFactura;
    private Integer idUsuario;
    private Double monto;
    private LocalDate fechaAbono;
    private String metodoPago;
    private String observacion;

}