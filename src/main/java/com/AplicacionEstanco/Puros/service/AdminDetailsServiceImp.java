package com.AplicacionEstanco.Puros.service;

import com.AplicacionEstanco.Puros.entity.Administrador;
import com.AplicacionEstanco.Puros.repository.AdministradorRepository;
import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de cargar los datos de autenticación de un administrador
 * desde la base de datos para el proceso de inicio de sesión de Spring Security.
 * 
 * @author Álvaro Allén
 */

@Service
public class AdminDetailsServiceImp implements UserDetailsService{

    /**
     * Repositorio utilizado para acceder a los administradores almacenados 
     * en la base de datos.
     */
    @Autowired
    private AdministradorRepository adminRepository;
    
    /**
     * Carga un administrador a partir de su nombre de usuario.
     * <p>
     * Este método es invocado automáticamente por Spring Security durante el
     * proceso de autenticación. Si el usuario existe, devuelve un objeto
     * {@link UserDetails} con sus credenciales y autoridades; en caso contrario,
     * lanza una excepción.
     * </p>
     * @param username nombre de uusario del administrador que intenta iniciar sesión.
     * @return un objeto {@link UserDetails} con la información necesaria para la autenticación.
     * @throws UsernameNotFoundException si no existe ningún administrador con el nombre de usuario indicado.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        Administrador administrador = adminRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        
        return new User(administrador.getUsername(), administrador.getPassword(), Collections.singletonList(new SimpleGrantedAuthority("ROLE_ADMIN")));
    }
    
}
