package com.AplicacionEstanco.Puros.controller;

import com.AplicacionEstanco.Puros.entity.Pais;
import com.AplicacionEstanco.Puros.service.PaisService;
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
 * Controlador encargado de gestionar todas las operaciones relacionadas con
 * los paises de los puros.
 * <p>
 * Permite listar, buscar, crear, editar y eliminar paises desde la interfaz
 * de administración.
 * </p>
 *
 * @author Álvaro Allén
 */

@Controller
@RequestMapping("/pais")
public class PaisController {
    
    @Autowired
    private PaisService paisService;
    
    /**
     * Muestra el listado de países con soporte para búsqueda y paginación.
     * 
     * @param modelo Modelo utilizdo para envair los datos a la vista.
     * @param busqueda Texto utilizado para filtrar los países por nombre.
     * Pude ser {@code null}.
     * @param pageable Información de la página solicitada (númeor de página 
     * tamaño y ordenación).
     * @return Nombre de la vista que muestra el listado de países.
     */
    @GetMapping
    public String mostrarPaises(Model modelo, @RequestParam(required = false) String busqueda, @PageableDefault(size = 5) Pageable pageable){
        
        Page<Pais> pagina = paisService.buscarPaises(busqueda, pageable);
        
        modelo.addAttribute("pagina", pagina);
        modelo.addAttribute("paises", pagina.getContent());
        modelo.addAttribute("busqueda", busqueda);
        
        return "paisAdministrador";
    }
    
    /**
     * Muestra el formulario para registrar un nuevo país.
     * 
     * @param modelo Modelo utilizado para enviar un objeto vacío de tipo
     * {@link País} a la vista.
     * @return Nombre de la vista del formulario de registro.
     */
    @GetMapping("/crear")
    public String mostrarRegistroPais(Model modelo){
        
        modelo.addAttribute("marca", new Pais());
        return "registroPais";
    }
    
    /**
     * Proceso el envñio del formulario de creación de un nuevo país.
     * <p>
     * Si existen errores de validación o el país ya existe, vuelve 
     * a mostrar el formulario con los mensajes de error correspondiente.
     * </p>
     * 
     * @param pais País recibido desde el formulario.
     * @param result Resultado de la validación de los datos introducidos.
     * @param redirectAttributes Atributos utilizados en una posible redirección.
     * @param modelo Modelo utilizado para devolver los datos a la vista.
     * @return Redirección al listado de países si la operación es correcta o
     * la vista del formulario en caso de error.
     */
    @PostMapping("/crear")
    public String registrarPais(@Valid @ModelAttribute Pais pais, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        
        modelo.addAttribute("pais", pais);
        
        try{
            if(result.hasErrors()){
                return "registroPais";
            }
            
            paisService.crearPais(pais);
            return "redirect:/pais";
        } catch(IllegalArgumentException ex){
            result.rejectValue("nombre", "pais.duplicada", ex.getMessage());
            return "registroPais";
        }
    }
    
    /**
     * Muestra el formulario de edición de un país existente.
     * 
     * @param modelo Modelo utilizado para enviar el país a la vista.
     * @param idPais Identificador del país que se desea editar.
     * @return Nombre de la vista del formulario de edición.
     */
    @GetMapping("/editar/{idPais}")
    public String mostrarEditarPais(Model modelo, @PathVariable Long idPais){
        
        Pais pais = paisService.buscarPaisPorId(idPais);
        modelo.addAttribute("pais", pais);
        
        return "editarPais";
    }
    
    /**
     * Procesa la modificación de un país existente.
     * <p>
     * Si la validación falla o se produce un error durante la actualización,
     * se vuelve a mostrar el formulario de edición.
     * </p>
     * 
     * @param idPais Identificador del país que se desea modificar.
     * @param pais Datos actualizados del país.
     * @param result Resultado de la validación.
     * @param redirectAttributes Atributos utilizados en una posible 
     * redirección
     * @param modelo Modelo utilizado para enviar los datos a la vista.
     * @return Redirección al listado de paises si la operación finaliza
     * correctamente o la vista de edición en caso de error.
     */
    @PostMapping("/editar/{idPais}")
    public String editarPais(@PathVariable Long idPais, @ModelAttribute Pais pais, BindingResult result, RedirectAttributes redirectAttributes, Model modelo){
        
        modelo.addAttribute("pais", pais);
        
        try{
            if(result.hasErrors()){
                return "editarPais";
            }
            
            paisService.editarPais(idPais, pais);
            return "redirect:/pais";
        } catch(IllegalArgumentException ex){
            return "editarPais";
        }
    }
    
    /**
     * Elimina un país y mantiene al usuario en una página válida del listado.
     * <p>
     * Si tras la eliminación la página actual queda vacía, se redirige a la 
     * página anterior.
     * </p>
     * 
     * @param idPais Identificador del país que se desea eliminar.
     * @param page Número de la página actual del listado.
     * @param busqueda Texto utilizado como filtro de búsqueda.
     * @return Redirección al listado de países con la página correspondiente.
     */
    @PostMapping("/eliminar/{idPais}")
    public String eliminarMarca(@PathVariable Long idPais, @RequestParam(defaultValue = "0") int page, @RequestParam String busqueda){
        
        paisService.eliminarPais(idPais);
        
        Page<Pais> pagina = paisService.buscarPaises(busqueda, PageRequest.of(page, 5));
        if(pagina.isEmpty() && page > 0){
            page --;
        }
        
        return "redirect:/pais?page=" + page;
    }
}
