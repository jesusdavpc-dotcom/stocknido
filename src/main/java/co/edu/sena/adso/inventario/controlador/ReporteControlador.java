package co.edu.sena.adso.inventario.controlador;

import co.edu.sena.adso.inventario.servicio.ReporteServicio;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ReporteControlador {
    private final ReporteServicio servicio;

    public ReporteControlador(ReporteServicio servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/reportes")
    public String reportes(
            @RequestParam(name = "desde", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(name = "hasta", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            Model model) {
        LocalDate fin = hasta == null ? LocalDate.now() : hasta;
        LocalDate inicio = desde == null ? fin : desde;
        var dias = servicio.porDia(inicio, fin);
        model.addAttribute("desde", inicio);
        model.addAttribute("hasta", fin);
        model.addAttribute("dias", dias);
        model.addAttribute("productos", servicio.porProducto(inicio, fin));
        model.addAttribute("total", servicio.total(dias));
        return "reportes/index";
    }
}