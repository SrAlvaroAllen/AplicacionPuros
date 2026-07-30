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
    
    /**
     * Muestra el listado de vitolas con soporte para búsqueda (filtrado) y paginación.
     * 
     * @param modelo Modelo utilizado para enviar los datos a la vista.
     * @param busqueda Texto utilizado para filtrar las vitolas por nombre. Puede ser
     * {@code null}.
     * @param pageable Información de la página solicitada (número de páginas, tamaño
     * y ordenación).
     * @return Nombre de la vista que muestra el listado de vitolas.
     */
    @GetMapping
    public String mostrarVitolas(Model modelo, @RequestParam(required = false) String busqueda, @PageableDefault(size = 5) Pageable pageable){
        
        Page<Vitola> pagina = vitolaService.buscarVitolas(busqueda, pageable);
        
        modelo.addAttribute("pagina", pagina);
        modelo.addAttribute("vitolas", pagina.getContent());
        modelo.addAttribute("busqueda", busqueda);
        
        return "vitolaAdministrador";
    }
    
    /**
     * Muestra el formulario para registrar una nueva vitola.
     * 
     * @param modelo Modelo utilizado para enviar un objeto vacío de tipo
     * {@link Vitola} a la vista.
     * @return Nombre de la vista del formulario de registro.
     */
    @GetMapping("/crear")
    public String mostrarRegistroVtitola(Model modelo){
        
        modelo.addAttribute("vitola", new Vitola());
        return "registroVitola";
    }
    
    /**
     * Procesa el envió del formulario de creación de una nueva vitola.
     * <p>
     * Si existen errores de validación o la vitola ya existe, vuelve
     * a mostrar el formulario con los mensajes de error correspondiente.
     * </p>
     * 
     * @param vitola Vitola recibida desde el formulario.
     * @param result Resultado de la validación de los datos introducidos.
     * @param redirectAttributes Atributos utilizados en un posible redirección.
     * @param modelo Modelo utilizado para devolver los datos a la vista.
     * @return Redirección al listado de vitolas si la operación es correcta
     * o la vista del formulario en caso de error.
     */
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
    
    /**
     * Muestra el formulario de edición de una vitola existente.
     * 
     * @param modelo Modelo utilizado para enviar la vitola a la vista.
     * @param idVitola Identificador de la vitola que se desea editar.
     * @return Nombre de la vista del formulario de edición.
     */
    @GetMapping("/editar/{idVitola}")
    public String mostrarEditarVitola(Model modelo, @PathVariable Long idVitola){
        
        Vitola vitola = vitolaService.buscarVitolaPorId(idVitola);
        modelo.addAttribute("vitola", vitola);
        
        return "editarVitola";
    }
    
    /**
     * Procesa la modificación de una vitola existente.
     * <p>
     * Si la validación falla o se produce un error durante la actualización,
     * se vuelve a mostrar el formulario de edición.
     * </p>
     * @param idVitola Identificador de la vitola que se desea modificar.
     * @param vitola Vitola con los datos actualizados.
     * @param result Resultado de la validación.
     * @param redirectAttributes Atributos utilizados en una posible redirección.
     * @param modelo Modelo utilizado para enviar los datos a la vista.
     * @return Redirección al listado de vitola si la operación finaliza 
     * correctamente a la vista de edición en caso de error.
     */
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
    
    /**
     * Elimina una vitola y mantiene al usuario en una página válida del listado.
     * <p>
     * Si tras la eliminación la página actual queda vacía, se redirige a la 
     * página anterior.
     * </p>
     * @param idVitola Identificador de la vitola que se desea eliminar.
     * @param page Número de la página actual del listado.
     * @param busqueda Texto utilizado pcomo filtro de búsqueda.
     * @return Redirección al listado de vitolas con la página correspondiente.
     */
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
