package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Pais;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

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
     * Obtiene una lista paginada con los paises correspondientes 
     * a la búsqueda.
     * 
     * @param busqueda Nombre del país que se quiere buscar.
     * @param pageable Información de la paginación de la lista.
     * @return lista paginada de los paises cuyo nombre coincida 
     * con la búsqueda.
     */
    public Page<Pais> buscarPaises(String busqueda, Pageable pageable);
    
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
     * @param paisEditado objeto con los nuevos datos del país.
     * @return el país actualizado.
     */
    public Pais editarPais(Long idPais, Pais paisEditado);
    
    /**
     * Elimina un país a partir de su identificador.
     * 
     * @param idPais identificador del país que se desea eliminar.
     */
    public void eliminarPais(Long idPais);
    
    /**
     * Comprueba si ya existe un país registrado con el nombre indicado.
     * 
     * @param nombre Nombre del país que se desea comprobar.
     * @return {@code true} si existe un país con ese nombre;
     * {@code false} en caso contrario.
     */
    public boolean existePais(String nombre);
    
    /**
     * Obtiene el número de puros asociados a un país.
     * 
     * @param idPais Identificador del país.
     * @return Número de puros del país.
     */
    long contarPuros(Long idPais);
}
