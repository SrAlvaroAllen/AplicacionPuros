package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Vitola;
import com.AplicacionEstanco.Puros.repository.VitolaRepository;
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
public class VitolaServiceImp implements VitolaService{

    @Autowired
    private VitolaRepository vitolaRepository;
    
    @Override
    public List<Vitola> listarVitolas() {
        
        return vitolaRepository.findAll();
    }
    
    @Override
    public Page<Vitola> buscarVitolas(String busqueda, Pageable pageable) {
        
        return vitolaRepository.buscarVitolas(busqueda, pageable);
    }

    @Override
    public Vitola buscarVitolaPorId(Long idVitola) {
        
        return vitolaRepository.findById(idVitola).orElseThrow(() -> new RuntimeException("Vitola no encontrada"));
    }

    @Override
    public Vitola crearVitola(Vitola vitola) {
        
        String nombre = vitola.getNombre().trim();
        
        nombre = nombre.substring(0, 1).toUpperCase() + nombre.substring(1).toLowerCase();
        
        vitola.setNombre(nombre);
        
        if(existeVitola(vitola.getNombre())){
            throw new IllegalArgumentException("La vitola existe en el sistema");
        } else{
            return vitolaRepository.save(vitola);
        }
    }

    @Override
    public Vitola editarVitola(Long idVitola, Vitola vitolaEditada) {
        
        Vitola vitola = buscarVitolaPorId(idVitola);
        
        vitola.setNombre(vitolaEditada.getNombre());
        
        vitolaRepository.save(vitola);
        
        return vitola;
    }

    @Override
    public void eliminarVitola(Long idVitola) {
        
        Vitola vitola = vitolaRepository.findById(idVitola).orElseThrow(() -> new RuntimeException("Vitola no encontrada"));
        
        if(!vitola.getPuros().isEmpty()){
            throw new IllegalStateException("No se puede eliminar la vitola porque tiene puros asociados.");
        }
        
        vitolaRepository.delete(vitola);
    }

    @Override
    public boolean existeVitola(String nombre) {
        
        return vitolaRepository.existsByNombre(nombre);
    }

    @Override
    public long contarPuros(Long idVitola) {
        
        return vitolaRepository.contarPuros(idVitola);
    }
    
}
