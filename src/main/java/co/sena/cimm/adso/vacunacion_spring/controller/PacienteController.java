package co.sena.cimm.adso.vacunacion_spring.controller;

import co.sena.cimm.adso.vacunacion_spring.model.Paciente;
import co.sena.cimm.adso.vacunacion_spring.service.PacienteService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * @Controller — equivale a @WebServlet del proyecto de Servlets
 * @RequestMapping("/pacientes") — prefijo base de todas las rutas
 */

@Controller
@RequestMapping("/pacientes")

public class PacienteController {

    private final PacienteService pacienteService;

    public PacienteController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    // ── GET /pacientes → listar todos ─────────────────────────────────
    // Equivale a: case "listar": en el doGet() del PacienteServlet
    @GetMapping
    public String listar(Model model) {
        // Model es el equivalente de request.setAttribute() en Servlets
        model.addAttribute("pacientes", pacienteService.listarTodos());
        return "pacientes/lista"; // → templates/pacientes/lista.html
    }

    // ── GET /pacientes/nuevo → mostrar formulario vacío ───────────────
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("paciente", new Paciente());
        return "pacientes/formulario"; // → templates/pacientes/formulario.html
    }

    // ── POST /pacientes → guardar nuevo paciente ──────────────────────
    // @ModelAttribute enlaza automáticamente los campos del form a Paciente
    // Equivale a: request.getParameter("nombres") + setNombres(...) manual
    @PostMapping
    public String guardar(@ModelAttribute Paciente paciente, RedirectAttributes redirectAttr) {
        pacienteService.guardar(paciente);
        redirectAttr.addFlashAttribute("mensaje", "Paciente guardado correctamente");
        return "redirect:/pacientes";
    }

    // ── GET /pacientes/{id}/editar → formulario con datos del paciente ─
    @GetMapping("/{id}/editar")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("paciente", pacienteService.buscarPorId(id));
        return "pacientes/formulario";
    }

    // ── POST /pacientes/{id} → actualizar paciente ────────────────────
    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute Paciente paciente,
            RedirectAttributes redirectAttr) {
        // El ID del path se asigna al objeto para que JPA haga UPDATE
        paciente.setId(id);
        pacienteService.guardar(paciente);
        redirectAttr.addFlashAttribute("mensaje", "Paciente actualizado");
        return "redirect:/pacientes";
    }

    // ── GET /pacientes/{id}/eliminar → eliminar paciente ──────────────
    @GetMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttr) {
        pacienteService.eliminar(id);
        redirectAttr.addFlashAttribute("mensaje", "Paciente eliminado");
        return "redirect:/pacientes";
    }

}
