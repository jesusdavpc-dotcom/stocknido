package co.edu.sena.adso.inventario.repositorio;

import co.edu.sena.adso.inventario.modelo.Compra;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompraRepositorio extends JpaRepository<Compra, Integer> {
    List<Compra> findTop50ByOrderByIdDesc();
}