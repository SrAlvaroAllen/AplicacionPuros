/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.AplicacionEstanco.Puros.controller;

import com.AplicacionEstanco.Puros.entity.Marca;
import com.AplicacionEstanco.Puros.service.MarcaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 *
 * @author Álvaro Allén
 */

@Controller
@RequestMapping("/marca")
public class MarcaController {
    
    @Autowired
    private MarcaService marcaService;
    
    @GetMapping
    public String mostrarMarcas(Model modelo){
        
        List<Marca> marcas = marcaService.listarMarcas();
        modelo.addAttribute("marcas", marcas);
        
        return "marcaAdministrador";
    }
}
