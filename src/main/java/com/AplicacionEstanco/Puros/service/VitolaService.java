package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Vitola;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Define las operaciones de negocio relacionadas con la gestión de vitolas.
 * 
 * @author Álvaro Allén
 */
public interface VitolaService {
   
    /**
     * Obtiene el listado de todas las vitolas registradas.
     * 
     * @return lista con todas las vitolas.
     */
    public List<Vitola> listarVitolas();
    
    /**
     * Obtiene una lista paginada con las vitolas correspondientes
     * a la búsqueda.
     * 
     * @param busqueda Nombre de la marca que se quiere buscar.
     * @param pageable Paginación de la lista.
     * @return Lista paginada de marcas cuyo nombre coincida con la búsqueda.
     */
    public Page<Vitola> buscarVitolas(String busqueda, Pageable pageable);
    
    /**
     * Busca una vitola a partir de su identificador.
     * 
     * @param idVitola identificador de la vitola.
     * @return la vitola correspondiente al identificador indicado.
     */
    public Vitola buscarVitolaPorId(Long idVitola);
    
    /**
     * Crea una nueva vitola.
     * 
     * @param vitola objeto que contiene la información de la nueva vitola.
     * @return la vitola creada.
     */
    public Vitola crearVitola(Vitola vitola);
    
    /**
     * Actualiza la información de una vitola existente.
     * 
     * @param idVitola identificador único de la vitola a editar.
     * @param vitola objeto con los nuevos datos de la vitola.
     * @return la vitola actualizada
     */
    public Vitola editarVitola(Long idVitola, Vitola vitola);
    
    /**
     * Elimna una vitola a partir de su identificador.
     * 
     * @param idVitola identificador de la vitola que se desea eliminar.
     */
    public void eliminarVitola(Long idVitola);
    
    /**
     * Comprueba si ya existe una vitola registrada con el nombre indicado.
     * 
     * @param nombre Nombre de la vitola que se desea comprobar.
     * @return {@code true} si existe una vitola con ese nombre;
     * {@code false} en caso contrario.
     */
    public boolean existeVitola(String nombre);
    
    /**
     * Obtiene el número de puros asociados a una vitola.
     * 
     * @param idVitola Identificador de la vitola.
     * @return Número de puros de la vitola.
     */
    long contarPuros(Long idVitola);
}
