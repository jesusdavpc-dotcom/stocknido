package co.edu.sena.adso.inventario.servicio;

import co.edu.sena.adso.inventario.dto.CompraForm;
import co.edu.sena.adso.inventario.dto.LineaForm;
import co.edu.sena.adso.inventario.modelo.*;
import co.edu.sena.adso.inventario.repositorio.CompraRepositorio;
import co.edu.sena.adso.inventario.repositorio.ProductoRepositorio;
import co.edu.sena.adso.inventario.repositorio.ProveedorRepositorio;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CompraServicio {
    private final CompraRepositorio compras;
    private final ProductoRepositorio productos;
    private final ProveedorRepositorio proveedores;

    public CompraServicio(CompraRepositorio compras, ProductoRepositorio productos,
                          ProveedorRepositorio proveedores) {
        this.compras = compras;
        this.productos = productos;
        this.proveedores = proveedores;
    }

    public List<Compra> ultimas() {
        return compras.findTop50ByOrderByIdDesc();
    }

    public List<Proveedor> proveedores() {
        return proveedores.findAllByOrderByNombreAsc();
    }

    public void crearProveedor(String nombre, String telefono) {
        if (nombre == null || nombre.isBlank()) {
            throw new ReglaNegocioException("El nombre es obligatorio");
        }
        Proveedor p = new Proveedor();
        p.setNombre(nombre.trim());
        p.setTelefono(telefono);
        proveedores.save(p);
    }

    // Registrar la compra aumenta el stock
    @Transactional
    public void registrar(CompraForm form, Usuario usuario) {
        if (form.getProveedorId() == null) {
            throw new ReglaNegocioException("Elija un proveedor");
        }
        Compra compra = new Compra();
        compra.setUsuario(usuario);
        compra.setProveedor(proveedores.findById(form.getProveedorId())
                .orElseThrow(() -> new ReglaNegocioException("El proveedor no existe")));

        for (LineaForm l : form.getLineas()) {
            if (l.getProductoId() == null) {
                continue;
            }
            if (l.getCantidad() == null || l.getCantidad() <= 0
                    || l.getCosto() == null || l.getCosto().signum() < 0) {
                throw new ReglaNegocioException("Cantidad o costo inválido");
            }
            Producto p = productos.bloquear(l.getProductoId())
                    .orElseThrow(() -> new ReglaNegocioException("Producto no encontrado"));
            p.setStock(p.getStock() + l.getCantidad());

            DetalleCompra d = new DetalleCompra();
            d.setCompra(compra);
            d.setProducto(p);
            d.setCantidad(l.getCantidad());
            d.setCosto(l.getCosto());
            compra.getDetalles().add(d);
            compra.setTotal(compra.getTotal().add(l.getCosto().multiply(BigDecimal.valueOf(l.getCantidad()))));
        }
        if (compra.getDetalles().isEmpty()) {
            throw new ReglaNegocioException("Agregue al menos un producto");
        }
        compras.save(compra);
    }
}