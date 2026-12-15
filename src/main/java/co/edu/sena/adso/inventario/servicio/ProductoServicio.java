package co.edu.sena.adso.inventario.servicio;

import co.edu.sena.adso.inventario.dto.ProductoForm;
import co.edu.sena.adso.inventario.modelo.Categoria;
import co.edu.sena.adso.inventario.modelo.Producto;
import co.edu.sena.adso.inventario.repositorio.CategoriaRepositorio;
import co.edu.sena.adso.inventario.repositorio.ProductoRepositorio;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoServicio {
    private final ProductoRepositorio productos;
    private final CategoriaRepositorio categorias;

    public ProductoServicio(ProductoRepositorio productos, CategoriaRepositorio categorias) {
        this.productos = productos;
        this.categorias = categorias;
    }

    public List<Producto> buscar(String texto) {
        return productos.buscar(texto == null ? "" : texto.trim());
    }

    public List<Producto> activos() {
        return productos.findByActivoTrueOrderByNombreAsc();
    }

    public List<Producto> alertas() {
        return productos.conAlerta();
    }

    public List<Categoria> categorias() {
        return categorias.findAllByOrderByNombreAsc();
    }

    public void crearCategoria(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new ReglaNegocioException("El nombre es obligatorio");
        }
        Categoria categoria = new Categoria();
        categoria.setNombre(nombre.trim());
        categorias.save(categoria);
    }

    public ProductoForm formulario(Integer id) {
        Producto p = obtener(id);
        ProductoForm f = new ProductoForm();
        f.setId(p.getId());
        f.setCodigo(p.getCodigo());
        f.setNombre(p.getNombre());
        f.setCategoriaId(p.getCategoria().getId());
        f.setPrecio(p.getPrecio());
        f.setStockMinimo(p.getStockMinimo());
        f.setActivo(p.isActivo());
        return f;
    }

    // El stock no se edita a mano: cambia con compras, ventas y anulaciones
    @Transactional
    public void guardar(ProductoForm f) {
        Producto p = f.getId() == null ? new Producto() : obtener(f.getId());
        p.setCodigo(f.getCodigo().trim());
        p.setNombre(f.getNombre().trim());
        p.setCategoria(categorias.findById(f.getCategoriaId())
                .orElseThrow(() -> new ReglaNegocioException("La categoría no existe")));
        p.setPrecio(f.getPrecio());
        p.setStockMinimo(f.getStockMinimo());
        p.setActivo(f.isActivo());
        productos.save(p);
    }

    private Producto obtener(Integer id) {
        return productos.findById(id)
                .orElseThrow(() -> new ReglaNegocioException("Producto no encontrado"));
    }
}