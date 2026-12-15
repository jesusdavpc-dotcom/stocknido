package co.edu.sena.adso.inventario.repositorio;

import co.edu.sena.adso.inventario.modelo.Producto;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoRepositorio extends JpaRepository<Producto, Integer> {

    @Query("select p from Producto p where lower(p.nombre) like lower(concat('%', :texto, '%')) "
            + "or lower(p.codigo) like lower(concat('%', :texto, '%')) order by p.nombre")
    List<Producto> buscar(@Param("texto") String texto);

    @Query("select p from Producto p where p.activo = true and p.stock <= p.stockMinimo order by p.stock")
    List<Producto> conAlerta();

    List<Producto> findByActivoTrueOrderByNombreAsc();

    // Bloquea la fila para que dos ventas no descuenten el mismo stock
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Producto p where p.id = :id")
    Optional<Producto> bloquear(@Param("id") Integer id);
}