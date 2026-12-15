package co.edu.sena.adso.inventario.controlador;

import co.edu.sena.adso.inventario.dto.ProductoForm;
import co.edu.sena.adso.inventario.servicio.ProductoServicio;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/productos")
public class ProductoControlador {
    private final ProductoServicio servicio;

    public ProductoControlador(ProductoServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping
    public String lista(@RequestParam(name = "buscar", defaultValue = "") String buscar, Model model) {
        model.addAttribute("productos", servicio.buscar(buscar));
        model.addAttribute("buscar", buscar);
        return "productos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        return formulario(new ProductoForm(), model);
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable("id") Integer id, Model model) {
        return formulario(servicio.formulario(id), model);
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("form") ProductoForm form, BindingResult errores,
                          Model model, RedirectAttributes flash) {
        if (errores.hasErrors()) {
            model.addAttribute("categorias", servicio.categorias());
            return "productos/formulario";
        }
        Acciones.intentar(flash, "Producto guardado", () -> servicio.guardar(form));
        return "redirect:/productos";
    }

    @PostMapping("/categorias")
    public String categoria(@RequestParam("nombre") String nombre, RedirectAttributes flash) {
        Acciones.intentar(flash, "Categoría creada", () -> servicio.crearCategoria(nombre));
        return "redirect:/productos";
    }

    private String formulario(ProductoForm form, Model model) {
        model.addAttribute("form", form);
        model.addAttribute("categorias", servicio.categorias());
        return "productos/formulario";
    }
}