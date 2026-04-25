package com.SistemaCobranza.CobranzaP.persistence;

import com.SistemaCobranza.CobranzaP.bean.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
 
    Optional<Usuario> findByUsername(String username);
}