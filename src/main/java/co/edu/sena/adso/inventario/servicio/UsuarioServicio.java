package co.edu.sena.adso.inventario.servicio;

import co.edu.sena.adso.inventario.dto.UsuarioForm;
import co.edu.sena.adso.inventario.modelo.Usuario;
import co.edu.sena.adso.inventario.repositorio.UsuarioRepositorio;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UsuarioServicio {
    private final UsuarioRepositorio usuarios;
    private final PasswordEncoder codificador;

    public UsuarioServicio(UsuarioRepositorio usuarios, PasswordEncoder codificador) {
        this.usuarios = usuarios;
        this.codificador = codificador;
    }

    public List<Usuario> listar() {
        return usuarios.findAllByOrderByNombreAsc();
    }

    public UsuarioForm formulario(Integer id) {
        Usuario u = obtener(id);
        UsuarioForm f = new UsuarioForm();
        f.setId(u.getId());
        f.setNombre(u.getNombre());
        f.setCorreo(u.getCorreo());
        f.setRol(u.getRol());
        f.setActivo(u.isActivo());
        return f;
    }

    @Transactional
    public void guardar(UsuarioForm f, Usuario actual) {
        Usuario u = f.getId() == null ? new Usuario() : obtener(f.getId());
        boolean claveNueva = f.getClave() != null && !f.getClave().isBlank();
        if ((f.getId() == null || claveNueva)
                && (!claveNueva || f.getClave().length() < 8 || f.getClave().length() > 70)) {
            throw new ReglaNegocioException("La contraseña debe tener entre 8 y 70 caracteres");
        }
        if (actual.getId().equals(f.getId()) && (!f.isActivo() || f.getRol() != u.getRol())) {
            throw new ReglaNegocioException("No puede desactivarse ni cambiar su propio rol");
        }
        u.setNombre(f.getNombre().trim());
        u.setCorreo(f.getCorreo().trim().toLowerCase());
        u.setRol(f.getRol());
        u.setActivo(f.isActivo());
        if (claveNueva) {
            u.setClaveHash(codificador.encode(f.getClave()));
        }
        usuarios.save(u);
    }

    private Usuario obtener(Integer id) {
        return usuarios.findById(id)
                .orElseThrow(() -> new ReglaNegocioException("Usuario no encontrado"));
    }
}