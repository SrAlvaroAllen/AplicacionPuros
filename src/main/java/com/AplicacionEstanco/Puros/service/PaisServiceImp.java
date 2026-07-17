package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Pais;
import com.AplicacionEstanco.Puros.repository.PaisRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author Álvaro Allén
 */
public class PaisServiceImp implements PaisService{

    @Autowired
    private PaisRepository paisRepository;
    
    @Override
    public List<Pais> listarPaises() {
        return paisRepository.findAll();
    }

    @Override
    public Pais buscarPaisPorId(Long idPais) {
        return paisRepository.findById(idPais).orElseThrow(() -> new RuntimeException("Pais no encontrado"));
    }

    @Override
    public Pais crearPais(Pais pais) {
        return paisRepository.save(pais);
    }

    @Override
    public Pais editarPais(Long idPais, Pais pais) {
        Pais paisOriginal = buscarPaisPorId(idPais);
        
        paisOriginal.setNombre(paisOriginal.getNombre());
        
        return paisRepository.save(pais);
    }

    @Override
    public boolean eliminarPais(Long idPais) {
        paisRepository.deleteById(idPais);
        
        if(buscarPaisPorId(idPais) == null){
            return true;
        } else{
            return false;
        }
    }
    
}
