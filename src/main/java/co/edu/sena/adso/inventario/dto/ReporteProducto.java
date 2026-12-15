package co.edu.sena.adso.inventario.dto;

import java.math.BigDecimal;

public interface ReporteProducto {
    String getProducto();
    BigDecimal getUnidades();
    BigDecimal getTotal();
}