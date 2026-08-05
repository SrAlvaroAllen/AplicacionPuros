package com.AplicacionEstanco.Puros.controller;

import com.AplicacionEstanco.Puros.entity.Estado;
import com.AplicacionEstanco.Puros.entity.Fortaleza;
import com.AplicacionEstanco.Puros.entity.Puro;
import com.AplicacionEstanco.Puros.service.MarcaService;
import com.AplicacionEstanco.Puros.service.PaisService;
import com.AplicacionEstanco.Puros.service.PuroService;
import com.AplicacionEstanco.Puros.service.VitolaService;
import jakarta.validation.Valid;
import java.util.List;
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
    
    @Autowired
    private MarcaService marcaService;
    
    @Autowired
    private VitolaService vitolaService;
    
    @Autowired
    private PaisService paisService;
    
    /**
     * Muestra el listado de puros con soporte para búsqueda (filtrado) y paginación.
     * 
     * @param modelo
     * @param busqueda
     * @param pageable
     * @return Nombre de la vista que muestra el listado de puros.
     */
    @GetMapping()
    public String mostrarPanelAdministrador(Model modelo, @RequestParam(required = false) String busqueda, @PageableDefault(size = 5) Pageable pageable){
        
        List<Puro> puros = puroService.listarPuros();
        
        modelo.addAttribute("puros", puros);
        
        return "menuAdministrador";
    }
    
    /**
     * Muestra el formulario para registrar un nuevo puro.
     * 
     * @param modelo Modelo utilizado para enviar un objeto vacío de tipo
     * {@link Puro} a la vista.
     * @return Nombre de la vista del formulario de registro.
     */
    @GetMapping("/crear")
    public String mostrarRegistroPuro(Model modelo){
        
        modelo.addAttribute("puro", new Puro());
        modelo.addAttribute("marcas", marcaService.listarMarcas());
        modelo.addAttribute("vitolas", vitolaService.listarVitolas());
        modelo.addAttribute("paises", paisService.listarPaises());
        
        return "registroPuro";
    }
    
    /**
     * Procesa el envio del formulario de creación de un nuevo puro.
     * <p>
     * Si existen errores de validación o la marca ya existe, vuelve
     * a mostrar el formulario con los mensajes de error correspondiente.
     * </p>
     * 
     * @param puro Puro recibido desde el formulario.
     * @param result Resultado de la validación de los datos introducidos.
     * @param redirectAttributes Atributos utilizados en una posible redirección.
     * @param modelo Modelo utilizado para devolver los datos a la vista.
     * @return Redirección al listado de puros si la operación es correcta
     * o la vista del formulario en caso de error.
     */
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
    
    /**
     * Muestra el formulario de edición de un puro existente.
     * 
     * @param modelo Modelo utilizado para enviar el puro a la vista.
     * @param idPuro Identificador del puro que se desea editar.
     * @return Nombre de la vista del formulario de edición.
     */
    @GetMapping("/editar/{idPuro}")
    public String mostrarEdicionPuro(Model modelo, @PathVariable Long idPuro){
        
        Puro puro = puroService.buscarPuroPorId(idPuro);
        modelo.addAttribute("puro", puro);
        modelo.addAttribute("marcas", marcaService.listarMarcas());
        modelo.addAttribute("vitolas", vitolaService.listarVitolas());
        modelo.addAttribute("paises", paisService.listarPaises());
        
        return "editarPuro";
    }
    
    /**
     * Procesa la información de un puro existente.
     * <p>
     * Si la validación falla o se produce un error durante la actualización,
     * se vuelve a mostrar el formulario de edición.
     * </p>
     * 
     * @param idPuro Identificador del puro que se desea modificar.
     * @param puro Puro con los datos actualizados.
     * @param result Resultado de la validación
     * @param redirectAttribute Atributos utilizados en una posible redirección.
     * @param modelo Modelo utilizado para enviar los datos a la vista.
     * @return Redirección al listado de puros si la operación finaliza 
     * correctamente o la vista de edición en caso de error.
     */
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
    
    /**
     * Elimina un puro y mantiene al usuario en una página válida del listado.
     * <p>
     * Si tras la eliminación la página actual queda vacía, se redirige a la 
     * página anterior.
     * </p>
     * 
     * @param idPuro Identificador de la marca que se desea eliminar.
     * @param page Número de la página actual del listado.
     * @param busqueda Texto utilizado como filtro de búsqueda.
     * @return Redirección al listado de marcas con la página correspondiente.
     */
    @PostMapping("/eliminar/{idPuro}")
    public String eliminarPuro(@PathVariable Long idPuro){
        
        puroService.eliminarPuro(idPuro);
        
        return "redirect:/admin";
    }
}
