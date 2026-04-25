package com.SistemaCobranza.CobranzaP.bean.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class FacturaRequestDto {
    private String codigo;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private Double montoBase;
    private String moneda;
    private Integer idCliente;    
    private Integer idUsuario;
    
}