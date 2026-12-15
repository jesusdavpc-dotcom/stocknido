package co.edu.sena.adso.inventario.controlador;

import co.edu.sena.adso.inventario.servicio.ProductoServicio;
import co.edu.sena.adso.inventario.servicio.ReporteServicio;
import java.time.LocalDate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PanelControlador {
    private final ProductoServicio productos;
    private final ReporteServicio reportes;

    public PanelControlador(ProductoServicio productos, ReporteServicio reportes) {
        this.productos = productos;
        this.reportes = reportes;
    }

    @GetMapping("/")
    public String panel(Model model) {
        LocalDate hoy = LocalDate.now();
        model.addAttribute("totalHoy", reportes.total(reportes.porDia(hoy, hoy)));
        model.addAttribute("alertas", productos.alertas());
        return "panel/index";
    }
}