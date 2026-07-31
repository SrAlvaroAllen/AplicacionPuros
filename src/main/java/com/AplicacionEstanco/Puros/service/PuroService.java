package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Estado;
import com.AplicacionEstanco.Puros.entity.Fortaleza;
import com.AplicacionEstanco.Puros.entity.Puro;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con la gestión de puros.
 * 
 * @author Álvaro Allén
 */
public interface PuroService {
    
    /**
     * Obtiene el listado de todos los puros registrados.
     * 
     * @return lista con todos los puros.
     */
    public List<Puro> listarPuros();
    
    /**
     * Busca los puros que cumplen los criterios de filtrado indicados.
     * Los parámetros pueden ser nulos para omitir un criterio de búsqueda.
     * 
     * @param nombre nombre o parte del nombre del puro.
     * @param idMarca identificador de la marca.
     * @param idPais identificador del país de origen.
     * @param idVitola identificador de la vitola.
     * @param fortaleza fortaleza del puro.
     * @param estado estado actual al puro.
     * @return lista de puros que cumplen los criterios de búsqueda.
     */
    public List<Puro> buscarPurosPorFiltro(String nombre, Long idMarca, Long idPais, Long idVitola, Fortaleza fortaleza, Estado estado);
    
    /**
     * Busca un puro a partir de su identificador.
     * 
     * @param idPuro identificador del puro.
     * @return el puro correspondiente al identificador indicado.
     */
    public Puro buscarPuroPorId(Long idPuro);
    
    /**
     * Crea un nuevo puro.
     * 
     * @param puro objeto que contiene la información del nuevo puro.
     * @return el puro creado.
     */
    public Puro crearPuro(Puro puro);
    
    /**
     * Actualiza la información de un puro existente.
     * 
     * @param idPuro identificador del puro que se desea editar.
     * @param puro objeto con los nuevos datos del puro.
     * @return el puro actualizado.
     */
    public Puro editarPuro(Long idPuro, Puro puro);
    
    /**
     * Elimina un puro a partir de su identificador.
     * 
     * @param idPuro identificador del puro que se desea eliminar.
     * @return {@code true} si el puro se ha eliminado correctamente,
     *         {@code false} en caso contrario.
     */
    public boolean eliminarPuro(Long idPuro);
    
    /**
     * Modifica el estado de un puro.
     * 
     * @param idPuro identificador del puro cuyo estado se desea modificar.
     * @param nuevoEstado nuevo estado que se asignará al puro.
     * @return el puro con el estado actualizado.
     */
    public Puro modificarEstadoPuro(Long idPuro, Estado nuevoEstado);
    
    /**
     * Comprueba si ya existe un puro registrado con el nombre indicado.
     * 
     * @param nombre Nombre del puro que se desea comprobar.
     * @return {@code true} si existe un puro con ese nobmre;
     * {@code false} en caso contrario.
     */
    public boolean existePuro(String nombre);
}
