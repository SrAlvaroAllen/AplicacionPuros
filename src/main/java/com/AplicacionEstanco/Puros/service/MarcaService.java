package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Marca;
import java.util.List;

/**
 * Define las operaciones de negocio relacionadas con la gestión de marcas.
 * 
 * @author Álvaro Allén
 */
public interface MarcaService {
    
    /**
     * Obtiene el listado de todas las marcas registradas.
     * 
     * @return lista con todas las marcas.
     */
    public List<Marca> listarMarcas();
    
    /**
     * Busca una marca a partir de su identificador.
     * 
     * @param idMarca identificador de la marca.
     * @return la marca correspondiente al identificador indicado.
     */
    public Marca buscarMarcaPorId(Long idMarca);
    
    /**
     * Crea una nueva marca.
     * 
     * @param marca objeto que contiene la información de la nueva marca.
     * @return la marca creada.
     */
    public Marca crearMarca(Marca marca);
    
    /**
     * Actualiza la información de una marca existente.
     * 
     * @param idMarca identificador único de la marca a editar.
     * @param marca objeto con los nuevos datos de la marca.
     * @return la marca actualizada.
     */
    public Marca editarMarca(Long idMarca, Marca marca);
    
    /**
     * Elimina una marca a partir de su identificador.
     * 
     * @param idMarca identificador de la marca que se desea eliminar
     * @return {@code true} si la marca se ha eliminado correctamente,
     *         {@code false} en caso contrario.
     */
    public boolean eliminarMarca(Long idMarca);
}
