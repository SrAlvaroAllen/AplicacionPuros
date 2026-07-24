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
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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
    
    @GetMapping("/crear")
    public String mostrarRegistroLibro(Model modelo){
        
        modelo.addAttribute("marca", new Marca());
        return "registroMarca";
    }
    
    @PostMapping("/crear")
    public String registrarMarca(@ModelAttribute Marca marca, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        
        modelo.addAttribute("marca", marca);
        
        try{
            if(result.hasErrors()){
                return "registroMarca";
            }
            
            marcaService.crearMarca(marca);
            return "redirect:/marca";
        } catch(IllegalArgumentException ex){
            return "registroMarca";
        }
    }
}
