package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Marca;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Álvaro Allén
 */
public interface MarcaRepository extends JpaRepository<Marca, Long>{
    
}
