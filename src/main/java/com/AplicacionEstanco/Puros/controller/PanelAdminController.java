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
@RequestMapping("/admin")
public class PanelAdminController {
    
    /**
     * Función mostrarPanelAdministrador
     * 
     * Muestra la página de administración después de 
     * superar el login correctamente.
     * Actua en la ruta "/admin".
     * 
     * @return String devuelve el nombre de la página HTML.
     */
    @GetMapping()
    public String mostrarPanelAdministrador(){
        
        return "menuAdministrador";
    }
}
