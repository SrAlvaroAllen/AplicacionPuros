package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Vitola;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repositorio encargado del acceso a los datos de la entidad {@link Vitola}.
 * <p>
 * Proporciona las operaciones CRUD básicas heredadas de {@link JpaRepository}
 * y métodos personalizadas para la búsqueda y validación de vitolas.
 * </p>
 *  
 * @author Álvaro Allén
 */
@Repository
public interface VitolaRepository extends JpaRepository<Vitola, Long>{
    
    /**
     * Obtiene una lista paginada de vitolas filtradas por su nombre.
     * <p>
     * Si el parámetro de búsqueda es {@code null} o una cadena vacía, 
     * devuelve todas las vitolas. En caso contrario, realiza una búsqueda 
     * parcial sin distinguir entre mayúsculas y minúsculas.
     * </p>
     * 
     * @param busqueda Texto utilizado para filtrar las vitolas por su nombre.
     * Puede ser {@code null} o vacío.
     * @param pageable Información de la paginación y ordenación de los 
     * resultados.
     * @return Página que contiene las vitolas encontradas.
     */
    @Query("""
           SELECT v FROM Vitola v WHERE(:busqueda IS NULL OR :busqueda = ''
           OR LOWER(v.nombre) LIKE LOWER(CONCAT('%',:busqueda,'%')))
           """)
    Page<Vitola> buscarVitolas(@Param("busqueda") String busqueda, Pageable pageable);
    
    /**
     * Comprueba si ya existe una vitola con el nombre indicado
     * @param nombre Nombre de la vitola que se desea comprobar.
     * @return {@code true} si existe una vitola con ese nombre;
     * {@code false} en caso contrario.
     */
    Boolean existsByNombre(String nombre);
    
    /**
     * Obtiene el número de puros asociados a una Vitola.
     * 
     * @param idVitola Identificador de la vitola.
     * @return Número de puros pertenecientes a la vitola.
     */
    @Query("""
           SELECT COUNT(p)
                  FROM Puro p
                  WHERE p.vitola.idVitola = :idVitola
           """)
    long contarPuros(@Param("idVitola") Long idVitola);
}
