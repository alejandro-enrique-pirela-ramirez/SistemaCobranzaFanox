package com.SistemaCobranza.CobranzaP.bean.dto;

import com.SistemaCobranza.CobranzaP.bean.entity.EstadoFactura;
import lombok.*;
import java.time.LocalDate;

@Data @AllArgsConstructor @NoArgsConstructor @Builder
public class FacturaResponseDto {
 
    private Integer idFactura;
    
    private String codigo;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private Double montoBase;
    private String moneda;         
    

    private Integer idCliente;
    private Integer idUsuario;
    

    private Double igv;
    private Double total;
    private Double saldo;
    private EstadoFactura estado;
    

    private ClienteResponseDto cliente; 
}