/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Puro;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repositorio encargado del acceso a los datos de la entidad {@link Puro}.
 * <p>
 * Proporciona las operaciones CRUD básicas heredadas de {@link JpaRepository}
 * y métodos personalizados para la búsqueda y validación de puros.
 * </p>
 * 
 * @author Álvaro Allén
 */
@Repository
public interface PuroRepository extends JpaRepository<Puro, Long>{
    
    /**
     * Obtiene una lista paginada de puros filtrados por su nombre.
     * <p>
     * Si el parámetro de búsqueda es {@code null} o una cadena vacía,
     * devuelve todos los puros. En caso contrario, realiza una búsqueda
     * parcial sin distinguir entre mayúsculas y minúsculas.
     * </p>
     * 
     * @param busqueda Texto utilizado para filtrar los puros por su nombre.
     * Puede ser {@code null} o vacío.
     * @param pageable Información de la paginación y ordenación de los 
     * resultados.
     * @return Página que contiene los puros encontrados.
     */
    @Query("""
           SELECT p FROM Puro p WHERE(:busqueda IS NULL OR :busqueda = ''
                      OR LOWER(p.nombre) LIKE LOWER(CONCAT('%',:busqueda,'%')))
           """)
    Page<Puro> buscarPuros(@Param("busqueda") String busqueda, Pageable pageable);
    
    /**
     * Comprueba si ya existe un puro con el nombre indicado.
     * 
     * @param nombre Nombre del puro que se desea comprobar.
     * @return {@code true} si existe un puro con ese nombre,
     * {@code false} en caso contrario.
     */
    Boolean existsByNombre(String nombre);
}
