/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.AplicacionEstanco.Puros.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author Usuario
 */

@Controller
@RequestMapping("/")
public class InicioController {
    
    /**
     * Función mostrarInicio
     * 
     * Función que devuelve el nombre de la pagina de inicio 
     * de la aplicación.
     * Actúa en la ruta "/".
     * @return String nombre del archivo HTML que se debe mostrar.
     */
    @GetMapping()
    public String mostrarInicio(){
        
        return "inicio";
    }
}
