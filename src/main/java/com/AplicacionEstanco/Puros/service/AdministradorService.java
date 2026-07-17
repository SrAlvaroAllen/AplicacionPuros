package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Administrador;

/**
 * Define las operaciones de negocio relacionadas con la gestión de administradores.
 * 
 * @author Álvaro Allén
 */
public interface AdministradorService {
    
    /**
     * Actualiza la información de un administrador existente.
     * 
     * @param idAdministrador identificador del administrador que se desea editar.
     * @param administrador objeto que contiene los nuevos datos del administrador.
     * @return el administrador actualizado.
     */
    public Administrador editarAdministrador(Long idAdministrador, Administrador administrador);
    
    /**
     * Busca un administrador a partir de su identificador.
     * 
     * @param idAdministrador identificador del administrador.
     * @return el administrador correspondiente al identificador indicado.
     */
    public Administrador buscarAdministradorPorId(Long idAdministrador);
}
