package co.edu.sena.adso.inventario.repositorio;

import co.edu.sena.adso.inventario.dto.ReporteDia;
import co.edu.sena.adso.inventario.dto.ReporteProducto;
import co.edu.sena.adso.inventario.modelo.Venta;
import jakarta.persistence.LockModeType;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VentaRepositorio extends JpaRepository<Venta, Integer> {

    List<Venta> findTop50ByOrderByIdDesc();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select v from Venta v where v.id = :id")
    Optional<Venta> bloquear(@Param("id") Integer id);

    @Query(value = """
            SELECT DATE_FORMAT(v.fecha, '%Y-%m-%d') AS dia, COUNT(*) AS ventas, SUM(v.total) AS total
            FROM venta v
            WHERE v.estado = 'CONFIRMADA' AND v.fecha >= :desde AND v.fecha < :hasta
            GROUP BY dia ORDER BY dia
            """, nativeQuery = true)
    List<ReporteDia> porDia(@Param("desde") LocalDateTime desde, @Param("hasta") LocalDateTime hasta);

    @Query(value = """
            SELECT p.nombre AS producto, SUM(d.cantidad) AS unidades,
                   SUM(d.cantidad * d.precio_unitario) AS total
            FROM detalle_venta d
            JOIN venta v ON v.id = d.venta_id
            JOIN producto p ON p.id = d.producto_id
            WHERE v.estado = 'CONFIRMADA' AND v.fecha >= :desde AND v.fecha < :hasta
            GROUP BY p.id, p.nombre ORDER BY unidades DESC
            """, nativeQuery = true)
    List<ReporteProducto> porProducto(@Param("desde") LocalDateTime desde, @Param("hasta") LocalDateTime hasta);
}