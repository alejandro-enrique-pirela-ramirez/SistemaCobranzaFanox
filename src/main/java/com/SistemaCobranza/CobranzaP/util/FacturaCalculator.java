package com.SistemaCobranza.CobranzaP.util;

import com.SistemaCobranza.CobranzaP.bean.entity.Abono;
import com.SistemaCobranza.CobranzaP.bean.entity.EstadoFactura;
import com.SistemaCobranza.CobranzaP.bean.entity.Factura;
import org.springframework.stereotype.Component;

@Component
public class FacturaCalculator {

    
    public void calcularFinanzas(Factura factura) {
        if (factura.getMontoBase() == null) {
            factura.setIgv(0.0);
            factura.setTotal(0.0);
            factura.setSaldo(0.0);
            return;
        }

     
        double igv = Math.round((factura.getMontoBase() * 0.18) * 100.0) / 100.0;
        double total = Math.round((factura.getMontoBase() + igv) * 100.0) / 100.0;
        
        factura.setIgv(igv);
        factura.setTotal(total);

    
        if (factura.getEstado() == EstadoFactura.PAGADA || factura.getEstado() == EstadoFactura.ANULADA) {
            factura.setSaldo(0.0);
        } else {
            double totalAbonos = 0.0;
            if (factura.getAbonos() != null && !factura.getAbonos().isEmpty()) {
                totalAbonos = factura.getAbonos().stream()
                        .mapToDouble(Abono::getMonto)
                        .sum();
            }
            
           
            double saldo = total - totalAbonos;
            factura.setSaldo(Math.max(0.0, Math.round(saldo * 100.0) / 100.0));
        }
    }
}