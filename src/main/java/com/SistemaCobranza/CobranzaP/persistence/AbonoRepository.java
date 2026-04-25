package com.SistemaCobranza.CobranzaP.persistence;

import com.SistemaCobranza.CobranzaP.bean.entity.Abono;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AbonoRepository extends JpaRepository<Abono, Integer> {
  
    List<Abono> findByFacturaIdFactura(Integer idFactura);
}