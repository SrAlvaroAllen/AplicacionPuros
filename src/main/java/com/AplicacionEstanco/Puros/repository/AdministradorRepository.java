package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Administrador;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Álvaro Allén
 */

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long>{
    
    Optional<Administrador> findByUsername(String username);
}
