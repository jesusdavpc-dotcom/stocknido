package co.edu.sena.adso.inventario.dto;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CompraForm {
    private Integer proveedorId;
    private List<LineaForm> lineas = new ArrayList<>();
}