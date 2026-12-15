package co.edu.sena.adso.inventario.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductoForm {
    private Integer id;

    @NotBlank(message = "El código es obligatorio")
    @Size(max = 30, message = "Código demasiado largo")
    private String codigo;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120, message = "Nombre demasiado largo")
    private String nombre;

    @NotNull(message = "Elija una categoría")
    private Integer categoriaId;

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0", message = "El precio no puede ser negativo")
    private BigDecimal precio;

    @Min(value = 0, message = "El stock mínimo no puede ser negativo")
    private int stockMinimo;

    private boolean activo = true;
}