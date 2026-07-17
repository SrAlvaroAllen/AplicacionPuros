package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Pais;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con la gestión de países.
 * 
 * @author Álvaro Allén
 */
public interface PaisService {
    
    /**
     * Obtiene el listado de todos los países registrados.
     * 
     * @return lista con todos los países.
     */
    public List<Pais> listarPaises();
    
    /**
     * Busca un país a partir de su identificador.
     * 
     * @param idPais identificador del país.
     * @return el país correspondiente al identificador indicado.
     */
    public Pais buscarPaisPorId(Long idPais);
    
    /**
     * Crea un nuevo país.
     * 
     * @param pais objeto que contiene la información del nuevo país.
     * @return el país creado.
     */
    public Pais crearPais(Pais pais);
    
    /**
     * Actualiza la información de un país existente.
     * 
     * @param idPais identificador único del pais a editar.
     * @param pais objeto con los nuevos datos del país.
     * @return el país actualizado.
     */
    public Pais editarPais(Long idPais, Pais pais);
    
    /**
     * Elimina un país a partir de su identificador.
     * 
     * @param idPais identificador del país que se desea eliminar.
     * @return {@code true} si el país se ha eliminado correctamente,
     *         {@code false} en caso contrario.
     */
    public boolean eliminarPais(Long idPais);
}
