package co.edu.sena.adso.inventario.controlador;

import co.edu.sena.adso.inventario.dto.UsuarioForm;
import co.edu.sena.adso.inventario.modelo.Rol;
import co.edu.sena.adso.inventario.servicio.UsuarioActualServicio;
import co.edu.sena.adso.inventario.servicio.UsuarioServicio;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
public class UsuarioControlador {
    private final UsuarioServicio servicio;
    private final UsuarioActualServicio usuarioActual;

    public UsuarioControlador(UsuarioServicio servicio, UsuarioActualServicio usuarioActual) {
        this.servicio = servicio;
        this.usuarioActual = usuarioActual;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("usuarios", servicio.listar());
        return "usuarios/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("form", new UsuarioForm());
        model.addAttribute("roles", Rol.values());
        return "usuarios/formulario";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable("id") Integer id, Model model) {
        model.addAttribute("form", servicio.formulario(id));
        model.addAttribute("roles", Rol.values());
        return "usuarios/formulario";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("form") UsuarioForm form, BindingResult errores,
                          Principal principal, Model model, RedirectAttributes flash) {
        if (errores.hasErrors()) {
            model.addAttribute("roles", Rol.values());
            return "usuarios/formulario";
        }
        Acciones.intentar(flash, "Usuario guardado",
                () -> servicio.guardar(form, usuarioActual.obtener(principal)));
        return "redirect:/usuarios";
    }
}