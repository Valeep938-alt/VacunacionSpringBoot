package co.sena.cimm.adso.vacunacion_spring.controller;

import co.sena.cimm.adso.vacunacion_spring.model.Vacuna;
import co.sena.cimm.adso.vacunacion_spring.service.VacunaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * @Controller — equivale a @WebServlet del proyecto de Servlets
 * @RequestMapping("/vacunas") — prefijo base de todas las rutas
 */

@Controller
@RequestMapping("/vacunas")

public class VacunaController {

    private final VacunaService vacunaService;

    public VacunaController(VacunaService vacunaService) {
        this.vacunaService = vacunaService;
    }

    // ── GET /vacunas → listar todas ───────────────────────────────────
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("vacunas", vacunaService.listarTodas());
        return "vacunas/lista"; // → templates/vacunas/lista.html
    }

    // ── GET /vacunas/nuevo → mostrar formulario vacío ─────────────────
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("vacuna", new Vacuna());
        return "vacunas/formulario"; // → templates/vacunas/formulario.html
    }

    // ── POST /vacunas → guardar nueva vacuna ──────────────────────────
    // @ModelAttribute enlaza automáticamente los campos del form a Vacuna
    @PostMapping
    public String guardar(@ModelAttribute Vacuna vacuna, RedirectAttributes redirectAttr) {
        vacunaService.guardar(vacuna);
        redirectAttr.addFlashAttribute("mensaje", "Vacuna guardada correctamente");
        return "redirect:/vacunas";
    }

    // ── GET /vacunas/{id}/editar → formulario con datos de la vacuna ──
    @GetMapping("/{id}/editar")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        model.addAttribute("vacuna", vacunaService.buscarPorId(id));
        return "vacunas/formulario";
    }

    // ── POST /vacunas/{id} → actualizar vacuna ────────────────────────
    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute Vacuna vacuna,
            RedirectAttributes redirectAttr) {
        // El ID del path se asigna al objeto para que JPA haga UPDATE
        vacuna.setId(id);
        vacunaService.guardar(vacuna);
        redirectAttr.addFlashAttribute("mensaje", "Vacuna actualizada");
        return "redirect:/vacunas";
    }

    // ── GET /vacunas/{id}/eliminar → eliminar vacuna ──────────────────
    @GetMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttr) {
        vacunaService.eliminar(id);
        redirectAttr.addFlashAttribute("mensaje", "Vacuna eliminada");
        return "redirect:/vacunas";
    }

}