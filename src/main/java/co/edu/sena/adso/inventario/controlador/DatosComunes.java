package co.edu.sena.adso.inventario.controlador;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class DatosComunes {

    // Sin login todavía, se muestra todo el menú
    @ModelAttribute("esAdmin")
    public boolean esAdmin(HttpServletRequest peticion) {
        return peticion.getUserPrincipal() == null || peticion.isUserInRole("ADMINISTRADOR");
    }
}