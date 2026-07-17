package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Administrador;
import com.AplicacionEstanco.Puros.repository.AdministradorRepository;
import org.springframework.beans.factory.annotation.Autowired;

/**
 *
 * @author Álvaro Allén
 */
public class AdministradorServiceImp implements AdministradorService{

    @Autowired
    private AdministradorRepository adminRepository;
    
    @Override
    public Administrador editarAdministrador(Long idAdministrador, Administrador administrador) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Administrador buscarAdministradorPorId(Long idAdministrador) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
