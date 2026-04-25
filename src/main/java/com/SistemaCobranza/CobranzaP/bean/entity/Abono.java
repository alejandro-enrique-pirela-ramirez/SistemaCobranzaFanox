package com.SistemaCobranza.CobranzaP.bean.entity;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "abono")
public class Abono implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_abono")
    private Integer idAbono;

    @Column(name = "monto", nullable = false)
    private Double monto;

    @Column(name = "fecha_abono", nullable = false)
    private LocalDate fechaAbono;

    @Column(name = "metodo_pago", nullable = false)
    private String metodoPago;

    @Column(name = "saldo_restante", nullable = false)
    private Double saldoRestante;

    @Column(name = "observacion")
    private String observacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_factura")
    private Factura factura;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
}