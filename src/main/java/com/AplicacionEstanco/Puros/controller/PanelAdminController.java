package com.AplicacionEstanco.Puros.controller;

import com.AplicacionEstanco.Puros.entity.Estado;
import com.AplicacionEstanco.Puros.entity.Fortaleza;
import com.AplicacionEstanco.Puros.entity.Puro;
import com.AplicacionEstanco.Puros.service.PuroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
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
 * Controlador encargado de gestionar todas las operaciones relacionadas con
 * los puros.
 * <p>
 * Permite listar, buscar, crear, editar y eliminar puros desde la interfaz 
 * de administración.
 * </p>
 *
 * @author Álvaro Allén
 */

@Controller
@RequestMapping("/admin")
public class PanelAdminController {
    
    @Autowired
    private PuroService puroService;
    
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
    public String mostrarPanelAdministrador(Model modelo, @RequestParam(required = false) String busqueda, @PageableDefault(size = 5) Pageable pageable){
        
        return "menuAdministrador";
    }
    
    @GetMapping("/crear")
    public String mostrarRegistroPuro(Model modelo){
        
        modelo.addAttribute("puro", new Puro());
        return "registroPuro";
    }
    
    @PostMapping("/crear")
    public String registrarPuro(@Valid @ModelAttribute Puro puro, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        
        modelo.addAttribute("puro", puro);
        
        try{
            if(result.hasErrors()){
                return "registroPuro";
            }
            
            puroService.crearPuro(puro);
            return "redirect:/admin";
        } catch(IllegalArgumentException ex){
            result.rejectValue("nombre", "puro.duplicado", ex.getMessage());
            return "registroPuro";
        }
    }
    
    @GetMapping("/editar/{idPuro}")
    public String mostrarEdicionPuro(Model modelo, @PathVariable Long idPuro){
        
        Puro puro = puroService.buscarPuroPorId(idPuro);
        modelo.addAttribute("puro", puro);
        
        return "editarPuro";
    }
    
    @PostMapping("/editar/{idPuro}")
    public String editarPuro(@PathVariable Long idPuro, @ModelAttribute Puro puro, BindingResult result, RedirectAttributes redirectAttribute, Model modelo){
        
        modelo.addAttribute("puro", puro);
        
        try{
            if(result.hasErrors()){
                return "editarPuro";
            }
            
            puroService.editarPuro(idPuro, puro);
            return "redirect:/admin";
        } catch(IllegalArgumentException ex){
            return "editarPuro";
        }
    }
    
    @PostMapping("/eliminar/{idPuro}")
    public String eliminarPuro(@PathVariable Long idPuro, @RequestParam(defaultValue = "0") int page, @RequestParam String busqueda){
        
        puroService.eliminarPuro(idPuro);
        
        return "redirect:/admin?page=" + page;
    }
}
