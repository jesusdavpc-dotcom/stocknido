package co.edu.sena.adso.inventario.servicio;

import co.edu.sena.adso.inventario.dto.ReporteDia;
import co.edu.sena.adso.inventario.dto.ReporteProducto;
import co.edu.sena.adso.inventario.repositorio.VentaRepositorio;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReporteServicio {
    private final VentaRepositorio ventas;

    public ReporteServicio(VentaRepositorio ventas) {
        this.ventas = ventas;
    }

    public List<ReporteDia> porDia(LocalDate desde, LocalDate hasta) {
        return ventas.porDia(desde.atStartOfDay(), hasta.plusDays(1).atStartOfDay());
    }

    public List<ReporteProducto> porProducto(LocalDate desde, LocalDate hasta) {
        return ventas.porProducto(desde.atStartOfDay(), hasta.plusDays(1).atStartOfDay());
    }

    public BigDecimal total(List<ReporteDia> dias) {
        return dias.stream().map(ReporteDia::getTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}