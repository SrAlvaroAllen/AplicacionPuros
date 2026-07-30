package com.AplicacionEstanco.Puros.controller;

import com.AplicacionEstanco.Puros.entity.Marca;
import com.AplicacionEstanco.Puros.service.MarcaService;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;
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
 * Controlador encargado de gestionar todas las operaciones relacionadas con
 * las marcas de puro.
 * 
 * <p>
 * Permite listar, buscar, crear, editar y eliminar marcas desde la interfaz 
 * de administración.
 * </p>
 * 
 * @author Álvaro Allén
 */

@Controller
@RequestMapping("/marca")
public class MarcaController {
    
    @Autowired
    private MarcaService marcaService;
    
    /**
     * Muestra el listado de marcas con soporte para búsqueda (filtrado) y paginación.
     * 
     * @param modelo Modelo utilizado para enviar los datos a la vista.
     * @param busqueda Texto utilizado para filtrar las marcas por nombre. Puede ser 
     * {@code null}.
     * @param pageable Información de la página solicitada (número de página, tamaño 
     * y ordenación).
     * @return Nombre de la vista que muestra el listado de marcas.
     */
    @GetMapping
    public String mostrarMarcas(Model modelo, @RequestParam(required = false) String busqueda, @PageableDefault(size = 5) Pageable pageable){
        
        Page<Marca> pagina = marcaService.buscarMarcas(busqueda, pageable);
        
        modelo.addAttribute("pagina", pagina);
        modelo.addAttribute("marcas", pagina.getContent());
        modelo.addAttribute("busqueda", busqueda);
        
        return "marcaAdministrador";
    }
    
    /**
     * Muestra el formulario para registrar una nueva marca.
     * 
     * @param modelo Modelo utilizado para enviar un objeto vacío de tipo
     * {@link Marca} a la vista.
     * @return Nombre de la vista del formulario de registro.
     */
    @GetMapping("/crear")
    public String mostrarRegistroMarca(Model modelo){
        
        modelo.addAttribute("marca", new Marca());
        return "registroMarca";
    }
    
    /**
     * Procesa el envió del formulario de creación de una nueva marca.
     * <p>
     * Si existen errores de validación o la marca ya existe, vuelve 
     * a mostrar el formulario con los mensajes de error correspondiente.
     * </p>
     * 
     * @param marca Marca recibida desde el formulario.
     * @param result Resultado de la validación de los datos introducidos.
     * @param redirectAttributes Atributos utilizados en una posible redirección.
     * @param modelo Modelo utilizado para devolver los datos a la vista.
     * @return Redirección al listado de marcas si la operacion es correcta 
     * o la vista del formulario en caso de error.
     */
    @PostMapping("/crear")
    public String registrarMarca(@Valid @ModelAttribute Marca marca, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        
        modelo.addAttribute("marca", marca);
        
        try{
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
    
    /**
     * Muestra el formulario de edición de una marca existente.
     * 
     * @param modelo Modelo utilizado para enviar la marca a la vista.
     * @param idMarca Identificador de la marca que se desea editar.
     * @return Nombre de la vista del formulario de edición.
     */
    @GetMapping("/editar/{idMarca}")
    public String mostrarEditarMarca(Model modelo, @PathVariable Long idMarca){
        
        Marca marca = marcaService.buscarMarcaPorId(idMarca);
        modelo.addAttribute("marca", marca);
        
        return "editarMarca";
    }
    
    /**
     * Procesa la modificación de una marca existente.
     * <p>
     * Si la validación falla o se produce un error durante la actualización,
     * se vuelve a mostrar el formulario de edición.
     * </p>
     * 
     * @param idMarca Identificador de la marca que se desea modificar.
     * @param marca Marca con los datos actualizados.
     * @param result Resultado de la validación.
     * @param redirectAttributes Atributos utilizados en una posible redirección.
     * @param modelo Modelo utilizado para enviar los datos a la vista.
     * @return Redirección al listado de marcas si la operación finaliza 
     * correctamente o la vista de edición en caso de error.
     */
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
    
    /**
     * Elimina una marca y mantiene al usuario en una página válida del listado.
     * <p>
     * Si tras la eliminación la página actual queda vacía, se redirige a la 
     * página anterior.
     * </p>
     * 
     * @param idMarca Identificador de la marca que se desea eliminar.
     * @param page Número de la página actual del listado.
     * @param busqueda Texto utilizado como filtro de búsqueda.
     * @return Redirección al listado de marcas con la página correspondiente.
     */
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
