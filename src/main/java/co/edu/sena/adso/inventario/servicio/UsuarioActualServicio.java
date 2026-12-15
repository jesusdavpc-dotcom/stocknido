package co.edu.sena.adso.inventario.servicio;

import co.edu.sena.adso.inventario.modelo.Usuario;
import co.edu.sena.adso.inventario.repositorio.UsuarioRepositorio;
import java.security.Principal;
import org.springframework.stereotype.Service;

@Service
public class UsuarioActualServicio {
    private final UsuarioRepositorio usuarios;

    public UsuarioActualServicio(UsuarioRepositorio usuarios) {
        this.usuarios = usuarios;
    }

    // Mientras no haya login se usa el administrador de prueba (id 1)
    public Usuario obtener(Principal principal) {
        var usuario = principal == null
                ? usuarios.findById(1)
                : usuarios.findByCorreo(principal.getName());
        return usuario.orElseThrow(() -> new ReglaNegocioException("Usuario no encontrado"));
    }
}