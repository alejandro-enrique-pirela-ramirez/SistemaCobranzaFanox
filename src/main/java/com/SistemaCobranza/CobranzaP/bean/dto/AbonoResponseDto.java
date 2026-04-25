package com.SistemaCobranza.CobranzaP.bean.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AbonoResponseDto {
    private Integer idAbono;       
    private Integer idFactura;
    private Integer idUsuario;
    private Double monto;
    private LocalDate fechaAbono;
    private String metodoPago;
    private String observacion;
    private Double saldoRestante;   
}