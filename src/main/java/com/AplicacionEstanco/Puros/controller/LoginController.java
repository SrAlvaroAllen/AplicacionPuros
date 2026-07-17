package com.AplicacionEstanco.Puros.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author Usuario
 */

@Controller
@RequestMapping("/login")
public class LoginController {
    
    /**
     * Función mostrarLogin
     * 
     * Muestra la página de login devolviendo su nombre.
     * Actúa en la ruta "/login".
     * 
     * @return String nombre de la página HTML
     */
    @GetMapping()
    public String mostrarLogin(){
        return "login";
    }
}
