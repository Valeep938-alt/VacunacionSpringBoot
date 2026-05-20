package co.sena.cimm.adso.vacunacion_spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador principal para la página de inicio del sistema de vacunación
 * 
 * @Controller — indica que esta clase es un controlador Spring MVC
 * Equivalente a un servlet que maneja las peticiones GET/POST
 */
@Controller
public class HomeController {

    /**
     * GET / o GET /index → muestra la página principal del sistema
     * 
     * @param model Model para pasar atributos a la vista
     * @return nombre de la plantilla Thymeleaf (sin extensión .html)
     */
    @GetMapping({"/", "/index", "/home"})
    public String index(Model model) {
        // Se puede agregar atributos al modelo si es necesario
        model.addAttribute("titulo", "Sistema de Vacunación");
        model.addAttribute("mensajeBienvenida", "Bienvenido al Sistema Integral de Vacunación");
        
        // Retorna la vista: src/main/resources/templates/index.html
        return "index";
    }
    
    /**
     * GET /login → muestra la página de login
     * 
     * @return nombre de la plantilla Thymeleaf para el login
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    /**
     * GET /acceso-denegado → muestra página de error cuando el usuario no tiene permisos
     * 
     * @return nombre de la plantilla Thymeleaf para acceso denegado
     */
    @GetMapping("/acceso-denegado")
    public String accesoDenegado() {
        return "acceso-denegado";
    }
}