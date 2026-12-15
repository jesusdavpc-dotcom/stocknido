package co.edu.sena.adso.inventario.dto;

import java.math.BigDecimal;

public interface ReporteDia {
    String getDia();
    Long getVentas();
    BigDecimal getTotal();
}