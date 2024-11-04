package uniandes.edu.co.proyecto.repositorio;

import java.time.LocalDate;
import java.util.Collection;
// import java.util.Enum;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.modelo.Producto;

public interface OrdenCompraRepository extends JpaRepository<OrdenCompra, Integer> {

        @Query(value = "SELECT * FROM ordenes_compras", nativeQuery = true)
        Collection<OrdenCompra> darOrdenesCompra();

        @Query(value = "SELECT * FROM ordenes_compras WHERE id_orden_compra= :id_orden_compra", nativeQuery = true)
        OrdenCompra darOrdenCompra(@Param("id_orden_compra") int id_orden_compra);

        @Query(value = "SELECT * FROM ordenes_compras ORDER BY id_orden_compra DESC FETCH FIRST 1 ROW ONLY", nativeQuery = true)
        OrdenCompra findLastInsertedOrder();

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO ordenes_compras (id_orden_compra, fecha_creacion, fecha_entrega, estado, sucursal_asociada, proveedor_asociado ) VALUES (secuencia_orden_compra.NEXTVAL, TO_DATE(:fecha_creacion, 'dd-MM-yyyy'), TO_DATE(:fecha_entrega, 'dd-MM-yyyy'), :estado, :sucursal_asociada, :proveedor_asociado)", nativeQuery = true)
        void insertOrdenCompra(@Param("fecha_creacion") LocalDate fecha_creacion,
                        @Param("fecha_entrega") LocalDate fecha_entrega,
                        @Param("estado") String estado, @Param("sucursal_asociada") Integer sucursal,
                        @Param("proveedor_asociado") Integer proveedor);

        @Modifying
        @Transactional
        @Query(value = "UPDATE ordenes_compras SET fecha_creacion = TO_DATE(:fecha_creacion, 'dd-MM-yyyy'), fecha_entrega = TO_DATE(:fecha_entrega, 'dd-MM-yyyy'), estado = :estado, sucursal_asociada = :sucursal_asociada, proveedor_asociado = :proveedor_asociado WHERE id_orden_compra = :id_orden_compra", nativeQuery = true)
        void actualizarOrdenCompra(@Param("id_orden_compra") int id_orden_compra,
                        @Param("fecha_creacion") LocalDate fecha_creacion,
                        @Param("fecha_entrega") LocalDate fecha_entrega,
                        @Param("estado") String estado, @Param("sucursal_asociada") Integer sucursal_asociada,
                        @Param("proveedor_asociado") Integer proveedor_asociado);

        @Modifying
        @Transactional
        @Query(value = "UPDATE ordenes_compras SET estado = 'ANULADA' WHERE id_orden_compra = :id_orden_compra", nativeQuery = true)
        void anularOrdenCompra(@Param("id_orden_compra") int id_orden_compra);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM ordenes_compras WHERE id_orden_compra = :id_orden_compra", nativeQuery = true)
        void eliminarOrdenCompra(@Param("id_orden_compra") int id_orden_compra);

        // Cambiar estado a ENTREGADA
        @Modifying
        @Query(value = "UPDATE ordenes_compras  SET estado = 'ENTREGADA' WHERE id_orden_compra = :id_orden_compra", nativeQuery = true)
        void actualizarEstadoOrdenCompra(@Param("id_orden_compra") int id_orden_compra);

}
