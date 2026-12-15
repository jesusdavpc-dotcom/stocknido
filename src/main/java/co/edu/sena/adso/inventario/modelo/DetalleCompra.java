package co.edu.sena.adso.inventario.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class DetalleCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    private Compra compra;

    @ManyToOne
    private Producto producto;

    private int cantidad;
    private BigDecimal costo;
}