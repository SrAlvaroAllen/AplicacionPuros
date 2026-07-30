package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Marca;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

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
     * Obtiene una lista paginada con las marcas correspondientes
     * a la búsqueda.
     * 
     * @param busqueda nombre de la marca que se quiere buscar.
     * @param pageable paginación de la lista.
     * @return lista paginada de marcas cuyo nombre coincida con 
     * la búsqueda.
     */
    public Page<Marca> buscarMarcas(String busqueda, Pageable pageable);
    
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
     */
    public void eliminarMarca(Long idMarca);
    
    /**
     * Comprueba si ya existe una marca registrada con el nombre indicado.
     * 
     * @param nombre Nombre de la marca que se desea comprobar.
     * @return {@code true} si existe una marca con ese nombre;
     * {@code false} en caso contrario.
     */
    public boolean existeMarca(String nombre);
    
    /**
     * Obtiene el número de puros asociados a una marca.
     * 
     * @param idMarca Identificador de la marca.
     * @return Número de puros de la marca.
     */
    long contarPuros(Long idMarca);
}
