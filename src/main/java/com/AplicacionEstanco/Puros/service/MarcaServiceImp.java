package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Marca;
import com.AplicacionEstanco.Puros.repository.MarcaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 *
 * @author Álvaro Allén
 */
@Service
public class MarcaServiceImp implements MarcaService{

    @Autowired
    private MarcaRepository marcaRepository;
    
    @Override
    public List<Marca> listarMarcas() {
        return marcaRepository.findAll();
    }

    @Override
    public Page<Marca> buscarMarcas(String busqueda, Pageable pageable) {
        
        return marcaRepository.buscarMarcas(busqueda, pageable);
    }
    
    @Override
    public Marca buscarMarcaPorId(Long idMarca) {
        return marcaRepository.findById(idMarca).orElseThrow(() -> new RuntimeException("Marca no encontrada"));
    }

    @Override
    public Marca crearMarca(Marca marca) {
        
        String nombre = marca.getNombre().trim();

        nombre = nombre.substring(0, 1).toUpperCase()
            + nombre.substring(1).toLowerCase();
        
        marca.setNombre(nombre);
        
        if(existeMarca(marca.getNombre())){
            throw new IllegalArgumentException("La marca existe en el sistema");
        } else{
            return marcaRepository.save(marca);
        }
    }

    @Override
    public Marca editarMarca(Long idMarca, Marca marcaEditada) {
        
        Marca marca = buscarMarcaPorId(idMarca);
        
        marca.setNombre(marcaEditada.getNombre());
        
        marcaRepository.save(marca);
        
        return marca; 
    }

    @Override
    public void eliminarMarca(Long idMarca) {

        Marca marca = marcaRepository.findById(idMarca)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));

        if (!marca.getPuros().isEmpty()) {
            throw new IllegalStateException(
                    "No se puede eliminar la marca porque tiene puros asociados.");
        }

        marcaRepository.delete(marca);
    }

    @Override
    public boolean existeMarca(String nombre) {
        
        return marcaRepository.existsByNombre(nombre);
    }

    @Override
    public long contarPuros(Long idMarca) {
        
        return marcaRepository.contarPuros(idMarca);
    }
}
