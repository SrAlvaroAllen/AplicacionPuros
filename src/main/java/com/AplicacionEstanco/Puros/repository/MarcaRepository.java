package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Marca;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repositorio encargado del acceso a los datos de la entidad {@link Marca}.
 * <p>
 * Proporciona las operaciones CRUD básicas heredadas de {@link JpaRepository}
 * y métodos personalizados para la búsqueda y validación de marcas.
 * </p>
 * 
 * @author Álvaro Allén
 */
@Repository
public interface MarcaRepository extends JpaRepository<Marca, Long>{
    /**
     * Obtiene una lista paginada de marcas filtradas por su nombre.
     * <p>
     * Si el parámetro de búsqueda es {@code null} o una cadena vacía,
     * devuelve todas las marcas. En caso contrario, realiza una búsqueda 
     * parcial sin distinguir entre mayúsculas y minúsculas.
     * </p>
     * 
     * @param busqueda Texto utilizado para filtrar las marcas por su nombre.
     * Puede ser {@code null} o vacío.
     * @param pageable Información de la paginación y ordenación de los 
     * resultados.
     * @return Página que contiene las marcas encontradas. 
     */
    @Query("""
           SELECT m FROM Marca m WHERE(:busqueda IS NULL OR :busqueda = ''
           OR LOWER(m.nombre) LIKE LOWER(CONCAT('%',:busqueda,'%')))
           """)
    Page<Marca> buscarMarcas(@Param("busqueda") String busqueda, Pageable pageable);
    
    /**
     * Comprueba si ya existe una marca con el nombre indicado.
     * 
     * @param nombre Nombre de la marca que se desea comprobar.
     * @return {@code true} si existe una marca con ese nombre;
     * {@code false} en caso contrario.
     */
    Boolean existsByNombre(String nombre);
    
    /**
     * Obtiene el número de puros asociados a una marca.
     * 
     * @param idMarca Identificador de la marca.
     * @return Número de puros pertenecientes a la marca.
     */
    @Query("""
           SELECT COUNT(p)
                  FROM Puro p
                  WHERE p.marca.idMarca = :idMarca
           """)
    long contarPuros(@Param("idMarca") Long idMarca);
}
