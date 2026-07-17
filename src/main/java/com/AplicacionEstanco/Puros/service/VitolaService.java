package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Vitola;
import java.util.List;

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
     * @return {@code true} si la vitola se ha eliminado correctamente,
     *         {@code false} en caso contrario.
     */
    public boolean eliminarVitola(Long idVitola);
}
