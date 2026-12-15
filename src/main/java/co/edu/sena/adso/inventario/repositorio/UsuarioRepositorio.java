package co.edu.sena.adso.inventario.repositorio;

import co.edu.sena.adso.inventario.modelo.Usuario;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByCorreo(String correo);
    List<Usuario> findAllByOrderByNombreAsc();
}