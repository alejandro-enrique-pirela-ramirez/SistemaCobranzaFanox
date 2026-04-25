package com.SistemaCobranza.CobranzaP.bean.entity;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "factura")
public class Factura implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_factura")
    private Integer idFactura;

    @Column(name = "codigo", unique = true, nullable = false)
    private String codigo;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDate fechaEmision;

    @Column(name = "fecha_vencimiento", nullable = false)
    private LocalDate fechaVencimiento;

    @Column(name = "monto_base", nullable = false)
    private Double montoBase;

    

    private Double igv;


    private Double total;


    private Double saldo;
 

    @Column(name = "moneda", nullable = false)
    private String moneda;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoFactura estado;

    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;

    @Column(name = "fecha_anulacion")
    private LocalDate fechaAnulacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente")
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @OneToMany(mappedBy = "factura", fetch = FetchType.LAZY)
    private List<Abono> abonos;

  
    public boolean esAnulable() {
        return this.estado == EstadoFactura.PENDIENTE
            || this.estado == EstadoFactura.ABONADA
            || this.estado == EstadoFactura.VENCIDA;
    }

    public void anular(String motivo) {
        if (!esAnulable()) {
            throw new IllegalStateException("No se puede anular una factura en estado: " + this.estado);
        }
        this.estado = EstadoFactura.ANULADA;
        this.motivoAnulacion = motivo;
        this.fechaAnulacion = LocalDate.now();
    }
}