package co.edu.sena.adso.inventario.controlador;

import co.edu.sena.adso.inventario.dto.CompraForm;
import co.edu.sena.adso.inventario.servicio.CompraServicio;
import co.edu.sena.adso.inventario.servicio.ProductoServicio;
import co.edu.sena.adso.inventario.servicio.UsuarioActualServicio;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/compras")
public class CompraControlador {
    private final CompraServicio compras;
    private final ProductoServicio productos;
    private final UsuarioActualServicio usuarioActual;

    public CompraControlador(CompraServicio compras, ProductoServicio productos,
                             UsuarioActualServicio usuarioActual) {
        this.compras = compras;
        this.productos = productos;
        this.usuarioActual = usuarioActual;
    }

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("productos", productos.activos());
        model.addAttribute("proveedores", compras.proveedores());
        model.addAttribute("compras", compras.ultimas());
        return "compras/lista";
    }

    @PostMapping
    public String registrar(@ModelAttribute CompraForm form, Principal principal, RedirectAttributes flash) {
        Acciones.intentar(flash, "Compra registrada",
                () -> compras.registrar(form, usuarioActual.obtener(principal)));
        return "redirect:/compras";
    }

    @PostMapping("/proveedores")
    public String proveedor(@RequestParam("nombre") String nombre,
                            @RequestParam(name = "telefono", defaultValue = "") String telefono,
                            RedirectAttributes flash) {
        Acciones.intentar(flash, "Proveedor creado", () -> compras.crearProveedor(nombre, telefono));
        return "redirect:/compras";
    }
}