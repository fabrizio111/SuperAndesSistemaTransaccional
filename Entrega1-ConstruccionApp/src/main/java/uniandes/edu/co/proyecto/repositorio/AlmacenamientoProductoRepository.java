package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import uniandes.edu.co.proyecto.modelo.AlmacenamientoProducto;
import uniandes.edu.co.proyecto.modelo.AlmacenamientoProductoPK;
import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.Producto;

public interface AlmacenamientoProductoRepository
                extends JpaRepository<AlmacenamientoProducto, AlmacenamientoProductoPK> {

        @Query(value = "SELECT * FROM almacenamiento_productos", nativeQuery = true)
        Collection<AlmacenamientoProducto> darAlmacenamientoProductos();

        @Query(value = "SELECT * FROM almacenamiento_productos WHERE bodega_asociada= :bodega_asociada AND producto_asociado = :producto_asociado", nativeQuery = true)
        AlmacenamientoProducto darAlmacenamientoProducto(
                        @Param("bodega_asociada") int bodega_asociada,
                        @Param("producto_asociado") String producto_asociado);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO almacenamiento_productos (bodega_asociada, producto_asociado, costo_prom_prod, capacidad_bod_prod, punto_re_orden) VALUES (:bodega_asociada, :producto_asociado, :costo_prom_prod, :capacidad_bod_prod, :punto_re_orden)", nativeQuery = true)
        void insertAlmacenamientoProducto(@Param("bodega_asociada") int bodegaAsociada,
                        @Param("producto_asociado") String productoAsociado,
                        @Param("costo_prom_prod") float costoPromedioProd,
                        @Param("capacidad_bod_prod") int capacidadBodegaProd,
                        @Param("punto_re_orden") int puntoReOrden);

        @Modifying
        @Transactional
        @Query(value = "UPDATE almacenamiento_productos SET bodega_asociada = :bodega_asociada, producto_asociado = :producto_asociado, costo_prom_prod = :costo_prom_prod, capacidad_bod_prod = :capacidad_bod_prod, punto_re_orden = :punto_re_orden WHERE bodega_asociada= :bodega_asociada AND producto_asociado = :producto_asociado", nativeQuery = true)
        void actualizarAlmacenamientoProducto(
                        @Param("bodega_asociada") int bodegaAsociada,
                        @Param("producto_asociado") String productoAsociado,
                        @Param("costo_prom_prod") float costoPromedioProd,
                        @Param("capacidad_bod_prod") int capacidadBodegaProd,
                        @Param("punto_re_orden") int puntoReOrden);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM almacenamiento_productos WHERE bodega_asociada= :bodega_asociada AND producto_asociado = :producto_asociado", nativeQuery = true)
        void eliminarAlmacenamientoProducto(@Param("bodega_asociada") int bodega_asociada,
                                        @Param("producto_asociado") String producto_asociado);
        // @Modifying
        // @Query("UPDATE AlmacenamientoProducto ap SET ap.cantidad = ap.cantidad +
        // :cantidad, ap.costoPromedio = :nuevoCostoPromedio WHERE ap.producto.id =
        // :productoId AND ap.bodega.id = :bodegaId")
        // void actualizarInventario(@Param("productoId") Long productoId,
        // @Param("bodegaId") Long bodegaId,
        // @Param("cantidad") int cantidad, @Param("nuevoCostoPromedio") double
        // nuevoCostoPromedio);

}
