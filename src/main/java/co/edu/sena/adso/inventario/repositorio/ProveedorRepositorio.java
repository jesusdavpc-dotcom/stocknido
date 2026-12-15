package co.edu.sena.adso.inventario.repositorio;

import co.edu.sena.adso.inventario.modelo.Proveedor;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProveedorRepositorio extends JpaRepository<Proveedor, Integer> {
    List<Proveedor> findAllByOrderByNombreAsc();
}