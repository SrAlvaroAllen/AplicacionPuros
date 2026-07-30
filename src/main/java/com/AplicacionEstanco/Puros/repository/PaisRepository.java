package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Marca;
import com.AplicacionEstanco.Puros.entity.Pais;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repositorio encargado del acceso a los datos de la entidad {@code Pais}.
 * <p>
 * Proporciona las operaciones CRUD básicas heredadas de {@link JpaRepository}
 * y métodos personalizados para la búsqueda y validación de marcas.
 * </p>
 * 
 * @author Álvaro Allén
 */
@Repository
public interface PaisRepository extends JpaRepository<Pais, Long>{
    
    /**
     * Obtiene una lista paginada de paises filtradas por su nombre.
     * <p>
     * Si el parámetro de búsqueda es {@code null} o una cadena vacía,
     * devuelve todos los paises. En caso contrario, realiza una búsqueda
     * parcial sin distiguir entre mayúsculas y minúsculas.
     * </p>
     * 
     * @param busqueda Texto utilizado para filtrar los paises por su nombre.
     * Puede ser {@code null} o vacío.
     * @param pageable Información de la paginación y ordenación de los
     * resultados.
     * @return Pagina que contiene los paises encontrados.
     */
    @Query("""
           SELECT p FROM Pais p WHERE(:busqueda IS NULL OR :busqueda = ''
                      OR LOWER(p.nombre) LIKE LOWER(CONCAT('%',:busqueda,'%')))
           """)
    Page<Pais> buscarPaises(@Param("busqueda") String busqueda, Pageable pageable);
    
    /**
     * Comprueba si ya existe un pais con el nombre indicado.
     * 
     * @param nombre Nombre del país que se desea comprobar.
     * @return {@code true} si existe una marca con ese nombre;
     * {@code false} en caso contrario.
     */
    Boolean existsByNombre(String nombre);
    
    /**
     * Obtiene el número de puros asociados a un país.
     * 
     * @param idPais Identificador del país.
     * @return Número de puros pertenecientes al país.
     */
    @Query("""
           SELECT COUNT(p)
                  FROM Puro p
                  WHERE p.pais.idPais = :idPais
           """)
    long contarPuros(@Param("idPais") Long idPais);
}
