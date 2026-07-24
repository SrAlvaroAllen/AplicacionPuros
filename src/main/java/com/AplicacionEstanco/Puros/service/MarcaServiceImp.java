package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Marca;
import com.AplicacionEstanco.Puros.repository.MarcaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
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
    public Marca buscarMarcaPorId(Long idMarca) {
        return marcaRepository.findById(idMarca).orElseThrow(() -> new RuntimeException("Marca no encontrada"));
    }

    @Override
    public Marca crearMarca(Marca marca) {
        return marcaRepository.save(marca);
    }

    @Override
    public Marca editarMarca(Long idMarca, Marca marca) {
        
        Marca marcaOriginal = buscarMarcaPorId(idMarca);
        
        marca.setNombre(marcaOriginal.getNombre());
        
        return marcaRepository.save(marca);
    }

    @Override
    public boolean eliminarMarca(Long idMarca) {
        
        marcaRepository.deleteById(idMarca);
        
        if(buscarMarcaPorId(idMarca) == null){
            return true;
        } else{
            return false;
        }
    }
    
}
