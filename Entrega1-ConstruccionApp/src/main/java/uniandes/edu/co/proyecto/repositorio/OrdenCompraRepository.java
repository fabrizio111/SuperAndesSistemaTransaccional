package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;
import java.util.Date;
// import java.util.Enum;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Enumeraciones.EstadosOrden;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.modelo.Proveedor;
import uniandes.edu.co.proyecto.modelo.Sucursal;

public interface OrdenCompraRepository extends JpaRepository<OrdenCompra, Integer> {

        @Query(value = "SELECT * FROM ordenes_compras", nativeQuery = true)
        Collection<OrdenCompra> darOrdenesCompra();

        @Query(value = "SELECT * FROM ordenes_compras WHERE id_orden_compra= :id_orden_compra", nativeQuery = true)
        OrdenCompra darOrdenCompra(@Param("id_orden_compra") int id_orden_compra);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO ordenes_compras (id_orden_compra, fecha_creacion, fecha_entrega, estado, sucursal_asociada, proveedor_asociado ) VALUES (secuencia_ordenes_compra.NEXTVAL, :fecha_creacion, :fecha_entrega, :estado, :sucursal_asociada, :proveedor_asociado)", nativeQuery = true)
        void insertOrdenCompra(@Param("fecha_creacion") Date fecha_creacion, @Param("fecha_entrega") Date fecha_entrega,
                        @Param("estado") EstadosOrden estadosOrden, @Param("sucursal_asociada") Sucursal sucursal,
                        @Param("proveedor_asociado") Proveedor proveedor);

        @Modifying
        @Transactional
        @Query(value = "UPDATE ordenes_compras SET fecha_creacion = :fecha_creacion, fecha_entrega = :fecha_entrega, estado = :estado, sucursal_asociada = :sucursal_asociada, proveedor_asociado = :proveedor_asociado WHERE id_orden_compra = :id_orden_compra", nativeQuery = true)
        void actualizarOrdenCompra(@Param("id_orden_compra") int id_orden_compra,
                        @Param("fecha_creacion") Date fecha_creacion, @Param("fecha_entrega") Date fecha_entrega,
                        @Param("estado") String estado, @Param("sucursal_asociada") String sucursal_asociada,
                        @Param("proveedor_asociado") String proveedor_asociado);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM ordenes_compras WHERE id_orden_compra = :id_orden_compra", nativeQuery = true)
        void eliminarOrdenCompra(@Param("id_orden_compra") int id_orden_compra);

}
