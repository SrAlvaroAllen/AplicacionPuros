package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Estado;
import com.AplicacionEstanco.Puros.entity.Fortaleza;
import com.AplicacionEstanco.Puros.entity.Puro;
import com.AplicacionEstanco.Puros.repository.PuroRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Álvaro Allén
 */

@Service
public class PuroServiceImp implements PuroService{
    
    @Autowired
    private PuroRepository puroRepository;

    @Override
    public List<Puro> listarPuros() {
        
        return puroRepository.findAll();
    }

    @Override
    public List<Puro> buscarPurosPorFiltro(String nombre, Long idMarca, Long idPais, Long idVitola, Fortaleza fortaleza, Estado estado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Puro buscarPuroPorId(Long idPuro) {
        
        return puroRepository.findById(idPuro).orElseThrow(() -> new RuntimeException("Puro no encontrado"));
    }

    @Override
    public Puro crearPuro(Puro puro) {
        
        return puroRepository.save(puro);
    }

    @Override
    public Puro editarPuro(Long idPuro, Puro puro) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean eliminarPuro(Long idPuro) {
        puroRepository.deleteById(idPuro);
        
        if(buscarPuroPorId(idPuro) == null){
            return true;
        } else{
            return false;
        }
    }

    @Override
    public Puro modificarEstadoPuro(Long idPuro, Estado nuevoEstado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean existePuro(String nombre) {
        
        return puroRepository.existsByNombre(nombre);
    }
    
}
