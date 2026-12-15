package co.edu.sena.adso.inventario.repositorio;

import co.edu.sena.adso.inventario.modelo.Categoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepositorio extends JpaRepository<Categoria, Integer> {
    List<Categoria> findAllByOrderByNombreAsc();
}