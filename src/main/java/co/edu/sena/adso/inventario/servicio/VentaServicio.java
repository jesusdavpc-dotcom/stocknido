package co.edu.sena.adso.inventario.servicio;

import co.edu.sena.adso.inventario.dto.LineaForm;
import co.edu.sena.adso.inventario.dto.VentaForm;
import co.edu.sena.adso.inventario.modelo.*;
import co.edu.sena.adso.inventario.repositorio.ProductoRepositorio;
import co.edu.sena.adso.inventario.repositorio.VentaRepositorio;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VentaServicio {
    private final VentaRepositorio ventas;
    private final ProductoRepositorio productos;

    public VentaServicio(VentaRepositorio ventas, ProductoRepositorio productos) {
        this.ventas = ventas;
        this.productos = productos;
    }

    public List<Venta> ultimas() {
        return ventas.findTop50ByOrderByIdDesc();
    }

    // Todo o nada: si una línea falla, no se guarda la venta ni cambia el stock
    @Transactional
    public Venta registrar(VentaForm form, Usuario usuario) {
        // Une productos repetidos y los ordena por id
        Map<Integer, Integer> cantidades = new TreeMap<>();
        for (LineaForm l : form.getLineas()) {
            if (l.getProductoId() == null) {
                continue;
            }
            if (l.getCantidad() == null || l.getCantidad() <= 0) {
                throw new ReglaNegocioException("Cantidad inválida");
            }
            cantidades.merge(l.getProductoId(), l.getCantidad(), Integer::sum);
        }
        if (cantidades.isEmpty()) {
            throw new ReglaNegocioException("Agregue al menos un producto");
        }

        Venta venta = new Venta();
        venta.setUsuario(usuario);
        cantidades.forEach((productoId, cantidad) -> {
            Producto p = productos.bloquear(productoId)
                    .filter(Producto::isActivo)
                    .orElseThrow(() -> new ReglaNegocioException("Producto no disponible"));
            if (p.getStock() < cantidad) {
                throw new ReglaNegocioException(
                        "Stock insuficiente de " + p.getNombre() + ": hay " + p.getStock());
            }
            p.setStock(p.getStock() - cantidad);

            DetalleVenta d = new DetalleVenta();
            d.setVenta(venta);
            d.setProducto(p);
            d.setCantidad(cantidad);
            d.setPrecioUnitario(p.getPrecio()); // precio vigente al vender
            venta.getDetalles().add(d);
            venta.setTotal(venta.getTotal().add(p.getPrecio().multiply(BigDecimal.valueOf(cantidad))));
        });
        return ventas.save(venta);
    }

    // Las ventas no se borran: se anulan y se devuelve el stock
    @Transactional
    public void anular(Integer id, String motivo) {
        if (motivo == null || motivo.isBlank() || motivo.length() > 200) {
            throw new ReglaNegocioException("Indique el motivo (máximo 200 caracteres)");
        }
        Venta venta = ventas.bloquear(id)
                .orElseThrow(() -> new ReglaNegocioException("Venta no encontrada"));
        if (venta.getEstado() == EstadoVenta.ANULADA) {
            throw new ReglaNegocioException("La venta ya está anulada");
        }
        for (DetalleVenta d : venta.getDetalles()) {
            Producto p = productos.bloquear(d.getProducto().getId()).orElseThrow();
            p.setStock(p.getStock() + d.getCantidad());
        }
        venta.setEstado(EstadoVenta.ANULADA);
        venta.setMotivoAnulacion(motivo.trim());
    }
}