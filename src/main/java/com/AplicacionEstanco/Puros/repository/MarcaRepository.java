package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Marca;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Álvaro Allén
 */
@Repository
public interface MarcaRepository extends JpaRepository<Marca, Long>{
    /**
     * 
     * @param busqueda
     * @param pageable
     * @return 
     */
    @Query("""
           SELECT m FROM Marca m WHERE(:busqueda IS NULL OR :busqueda = ''
           OR LOWER(m.nombre) LIKE LOWER(CONCAT('%',:busqueda,'%')))
           """)
    Page<Marca> buscarMarcas(@Param("busqueda") String busqueda, Pageable pageable);
    
    /**
     * 
     * @param nombre
     * @return 
     */
    Boolean existsByNombre(String nombre);
}
