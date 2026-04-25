package com.SistemaCobranza.CobranzaP.persistence;

import com.SistemaCobranza.CobranzaP.bean.entity.EstadoFactura;
import com.SistemaCobranza.CobranzaP.bean.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FacturaRepository extends JpaRepository<Factura, Integer> {
    List<Factura> findByClienteIdCliente(Integer idCliente);
    List<Factura> findByEstado(EstadoFactura estado);      
}