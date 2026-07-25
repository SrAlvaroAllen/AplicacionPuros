/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.AplicacionEstanco.Puros.controller;

import com.AplicacionEstanco.Puros.entity.Marca;
import com.AplicacionEstanco.Puros.service.MarcaService;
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
 *
 * @author Álvaro Allén
 */

@Controller
@RequestMapping("/marca")
public class MarcaController {
    
    @Autowired
    private MarcaService marcaService;
    
    @GetMapping
    public String mostrarMarcas(Model modelo, @RequestParam(required = false) String busqueda, @PageableDefault(size = 5) Pageable pageable){
        
        Page<Marca> pagina = marcaService.buscarMarcas(busqueda, pageable);
        
        modelo.addAttribute("pagina", pagina);
        modelo.addAttribute("marcas", pagina.getContent());
        modelo.addAttribute("busqueda", busqueda);
        
        return "marcaAdministrador";
    }
    
    @GetMapping("/crear")
    public String mostrarRegistroLibro(Model modelo){
        
        modelo.addAttribute("marca", new Marca());
        return "registroMarca";
    }
    
    @PostMapping("/crear")
    public String registrarMarca(@Valid @ModelAttribute Marca marca, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        
        modelo.addAttribute("marca", marca);
        
        try{
            System.out.println("Nombre: '" + marca.getNombre() + "'");
            if(result.hasErrors()){
                return "registroMarca";
            }
            
            marcaService.crearMarca(marca);
            return "redirect:/marca";
        } catch(IllegalArgumentException ex){
            result.rejectValue("nombre", "marca.duplicada", ex.getMessage());
            return "registroMarca";
        }
    }
    
    @GetMapping("/editar/{idMarca}")
    public String mostrarEditarMarca(Model modelo, @PathVariable Long idMarca){
        
        Marca marca = marcaService.buscarMarcaPorId(idMarca);
        modelo.addAttribute("marca", marca);
        
        return "editarMarca";
    }
    
    @PostMapping("/editar/{idMarca}")
    public String editarMarca(@PathVariable Long idMarca, @ModelAttribute Marca marca, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        modelo.addAttribute("marca", marca);
        
        try{
            if(result.hasErrors()){
                return "editarMarca";
            }
            
            marcaService.editarMarca(idMarca, marca);
            return "redirect:/marca";
        } catch(IllegalArgumentException ex){
            return "editarMarca";
        }
    }
    
    @PostMapping("/eliminar/{idMarca}")
    public String eliminarMarca(@PathVariable Long idMarca, @RequestParam(defaultValue = "0") int page, @RequestParam String busqueda){
        
        marcaService.eliminarMarca(idMarca);
        
        Page<Marca> pagina = marcaService.buscarMarcas(busqueda, PageRequest.of(page, 5));
        
        if(pagina.isEmpty() && page > 0){
            page --;
        }
        
        return "redirect:/marca?page=" + page;
    }
}
