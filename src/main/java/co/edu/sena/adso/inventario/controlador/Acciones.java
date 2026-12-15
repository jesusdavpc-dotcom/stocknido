package co.edu.sena.adso.inventario.controlador;

import co.edu.sena.adso.inventario.servicio.ReglaNegocioException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

// Ejecuta una acción y deja el mensaje de éxito o de error para la siguiente pantalla
final class Acciones {
    private Acciones() {
    }

    static void intentar(RedirectAttributes flash, String exito, Runnable accion) {
        try {
            accion.run();
            flash.addFlashAttribute("mensaje", exito);
        } catch (ReglaNegocioException e) {
            flash.addFlashAttribute("error", e.getMessage());
        } catch (DataIntegrityViolationException e) {
            flash.addFlashAttribute("error", "Ese registro ya existe (código, correo o nombre repetido)");
        }
    }
}