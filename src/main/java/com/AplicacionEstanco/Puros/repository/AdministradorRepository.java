package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Administrador;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Álvaro Allén
 */

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long>{
    
    @Query(value = """
        SELECT *
        FROM administrador
        WHERE BINARY username = :username
        """, nativeQuery = true)
    Optional<Administrador> findByUsername(@Param("username") String username);
}
