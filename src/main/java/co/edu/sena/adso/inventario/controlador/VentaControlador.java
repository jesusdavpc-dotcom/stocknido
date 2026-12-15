package co.edu.sena.adso.inventario.controlador;

import co.edu.sena.adso.inventario.dto.VentaForm;
import co.edu.sena.adso.inventario.servicio.ProductoServicio;
import co.edu.sena.adso.inventario.servicio.UsuarioActualServicio;
import co.edu.sena.adso.inventario.servicio.VentaServicio;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ventas")
public class VentaControlador {
    private final VentaServicio ventas;
    private final ProductoServicio productos;
    private final UsuarioActualServicio usuarioActual;

    public VentaControlador(VentaServicio ventas, ProductoServicio productos,
                            UsuarioActualServicio usuarioActual) {
        this.ventas = ventas;
        this.productos = productos;
        this.usuarioActual = usuarioActual;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("productos", productos.activos());
        model.addAttribute("ventas", ventas.ultimas());
        return "ventas/lista";
    }

    @PostMapping
    public String registrar(@ModelAttribute VentaForm form, Principal principal, RedirectAttributes flash) {
        Acciones.intentar(flash, "Venta registrada",
                () -> ventas.registrar(form, usuarioActual.obtener(principal)));
        return "redirect:/ventas";
    }

    @PostMapping("/{id}/anular")
    public String anular(@PathVariable("id") Integer id, @RequestParam("motivo") String motivo,
                         RedirectAttributes flash) {
        Acciones.intentar(flash, "Venta anulada, stock devuelto", () -> ventas.anular(id, motivo));
        return "redirect:/ventas";
    }
}