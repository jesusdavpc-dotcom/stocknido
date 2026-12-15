package co.edu.sena.adso.inventario.dto;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LineaForm {
    private Integer productoId;
    private Integer cantidad;
    private BigDecimal costo; // solo se usa en compras
}