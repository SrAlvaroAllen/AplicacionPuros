/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.AplicacionEstanco.Puros.controller;

import com.AplicacionEstanco.Puros.entity.Vitola;
import com.AplicacionEstanco.Puros.service.VitolaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador encargado de gestionar todas las operaciones relacionadas 
 * con las vitolas de puro.
 * <p>
 * Permite listar, buscar, crear, editar y eliminar marcas desde la 
 * interfaz de administración.
 * </p>
 *
 * @author Álvaro Allén
 */
@Controller
@RequestMapping("/vitola")
public class VitolaController {
    
    @Autowired
    private VitolaService vitolaService;
    
    @GetMapping
    public String mostrarVitolas(Model modelo, @RequestParam(required = false) String busqueda, @PageableDefault(size = 5) Pageable pageable){
        
        Page<Vitola> pagina = vitolaService.buscarVitolas(busqueda, pageable);
        
        modelo.addAttribute("pagina", pagina);
        modelo.addAttribute("vitolas", pagina.getContent());
        modelo.addAttribute("busqueda", busqueda);
        
        return "vitolaAdministrador";
    }
    
    @GetMapping("/crear")
    public String mostrarRegistroVtitola(Model modelo){
        
        modelo.addAttribute("vitola", new Vitola());
        return "registroVitola";
    }
    
    @PostMapping("/crear")
    public String registrarVitola(@Valid @ModelAttribute Vitola vitola, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        
        modelo.addAttribute("vitola", vitola);
        try{
            if(result.hasErrors()){
                return "registroVitola";
            }
            
            vitolaService.crearVitola(vitola);
            return "redirect:/vitola";
        } catch(IllegalArgumentException ex){
            result.rejectValue("nombre", "vitola.duplicada", ex.getMessage());
            return "registroVitola";
        }
    }
    
    @GetMapping("/editar/{idVitola}")
    public String mostrarEditarVitola(Model modelo, @PathVariable Long idVitola){
        
        Vitola vitola = vitolaService.buscarVitolaPorId(idVitola);
        modelo.addAttribute("vitola", vitola);
        
        return "editarVitola";
    }
    
    @PostMapping("/editar/{idVitola}")
    public String editarVitola(@PathVariable Long idVitola, @ModelAttribute Vitola vitola, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        
        modelo.addAttribute("vitola", vitola);
        
        try{
            if(result.hasErrors()){
                return "editarVitola";
            }
            
            vitolaService.editarVitola(idVitola, vitola);
            return "redirect:/vitola";
        } catch (IllegalArgumentException ex){
            return "editarVitola";
        }
    }
    
    @PostMapping("/eliminar/{idVitola}")
    public String eliminarVitola(@PathVariable Long idVitola, @RequestParam(defaultValue = "0") int page, @RequestParam String busqueda){
        
        vitolaService.eliminarVitola(idVitola);
        
        Page<Vitola> pagina = vitolaService.buscarVitolas(busqueda, PageRequest.of(page, 5));
        
        if(pagina.isEmpty() && page > 0){
            page --;
        }
        
        return "redirect:/marca?page=" + page;
    }
}
