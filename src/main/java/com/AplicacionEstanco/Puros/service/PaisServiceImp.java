package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Pais;
import com.AplicacionEstanco.Puros.repository.PaisRepository;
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
public class PaisServiceImp implements PaisService{

    @Autowired
    private PaisRepository paisRepository;
    
    @Override
    public List<Pais> listarPaises() {
        return paisRepository.findAll();
    }

    @Override
    public Page<Pais> buscarPaises(String busqueda, Pageable pageable) {
        
        return paisRepository.buscarPaises(busqueda, pageable);
    }
    
    @Override
    public Pais buscarPaisPorId(Long idPais) {
        
        return paisRepository.findById(idPais).orElseThrow(() -> new RuntimeException("Pais no encontrado"));
    }

    @Override
    public Pais crearPais(Pais pais) {
        
        String nombre = pais.getNombre().trim();
        
        nombre = nombre.substring(0, 1).toUpperCase() + nombre.substring(1).toLowerCase();
        
        pais.setNombre(nombre);
        
        if(existePais(pais.getNombre())){
            throw new IllegalArgumentException("El país ya existe en el sistema");
        } else{
            return paisRepository.save(pais);
        }
    }

    @Override
    public Pais editarPais(Long idPais, Pais paisEditado) {
        
        Pais pais = buscarPaisPorId(idPais);
        
        pais.setNombre(paisEditado.getNombre());
        paisRepository.save(pais);
        
        return pais;
    }

    @Override
    public void eliminarPais(Long idPais) {
        Pais pais = buscarPaisPorId(idPais);
        
        if(!pais.getPuros().isEmpty()){
            throw new IllegalStateException("No se puede eliminar el pais por tiene puros asociados.");
        }
        
        paisRepository.delete(pais);
    }

    @Override
    public boolean existePais(String nombre) {
        
        return paisRepository.existsByNombre(nombre);
    }

    @Override
    public long contarPuros(Long idPais) {
        
        return paisRepository.contarPuros(idPais);
    }
    
}
