package co.edu.sena.adso.inventario.dto;

import co.edu.sena.adso.inventario.modelo.Rol;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UsuarioForm {
    private Integer id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Correo inválido")
    private String correo;

    private String clave;

    @NotNull(message = "Elija un rol")
    private Rol rol = Rol.VENDEDOR;

    private boolean activo = true;
}