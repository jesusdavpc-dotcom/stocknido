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
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String codigo;
    private String nombre;

    @ManyToOne
    private Categoria categoria;

    private BigDecimal precio;
    private int stock;
    private int stockMinimo;
    private boolean activo = true;

    public boolean isEnAlerta() {
        return stock <= stockMinimo;
    }
}