package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Vitola;
import com.AplicacionEstanco.Puros.repository.VitolaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Álvaro Allén
 */
@Service
public class VitolaServiceImp implements VitolaService{

    @Autowired
    private VitolaRepository vitolaRepository;
    
    @Override
    public List<Vitola> listarVitolas() {
        
        return vitolaRepository.findAll();
    }

    @Override
    public Vitola buscarVitolaPorId(Long idVitola) {
        
        return vitolaRepository.findById(idVitola).orElseThrow(() -> new RuntimeException("Vitola no encontrada"));
    }

    @Override
    public Vitola crearVitola(Vitola vitola) {
        
        return vitolaRepository.save(vitola);
    }

    @Override
    public Vitola editarVitola(Long idVitola, Vitola vitola) {
        
        Vitola vitolaOriginal = buscarVitolaPorId(idVitola);
        
        vitola.setNombre(vitolaOriginal.getNombre());
        
        return vitolaRepository.save(vitola);
    }

    @Override
    public boolean eliminarVitola(Long idVitola) {
        
        vitolaRepository.deleteById(idVitola);
        
        if(buscarVitolaPorId(idVitola) == null){
            return true;
        } else{
            return false;
        }
    }
    
}
