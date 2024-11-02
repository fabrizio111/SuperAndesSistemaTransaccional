package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.AlmacenamientoProducto;
import uniandes.edu.co.proyecto.modelo.AlmacenamientoProductoPK;
import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.Producto;

public interface AlmacenamientoProductoRepository
                extends JpaRepository<AlmacenamientoProducto, AlmacenamientoProductoPK> {

        @Query(value = "SELECT * FROM almacenamiento_productos", nativeQuery = true)
        Collection<AlmacenamientoProducto> darAlmacenamientoProductos();

        @Query(value = "SELECT * FROM almacenamiento_productos WHERE idAlmacenamientoProducto= :idAlmacenamientoProducto", nativeQuery = true)
        AlmacenamientoProducto darAlmacenamientoProducto(
                        @Param("idAlmacenamientoProducto") int idAlmacenamientoProducto);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO almacenamiento_productos (id_Bodega, codigo_Barras, costoPromedioProducto, capacidadBodegaProducto, puntoReorden) VALUES (:bodegaAsociada, :productoAsociado, :costoPromedioProd, :capacidadBodegaProd, :puntoReOrden)", nativeQuery = true)
        void insertAlmacenamientoProducto(@Param("bodegaAsociada") Bodega bodegaAsociada,
                        @Param("productoAsociado") Producto productoAsociado,
                        @Param("costoPromedioProd") float costoPromedioProd,
                        @Param("capacidadBodegaProd") int capacidadBodegaProd,
                        @Param("puntoReOrden") int puntoReOrden);

        @Modifying
        @Transactional
        @Query(value = "UPDATE almacenamiento_productos SET bodegaAsociada = :bodegaAsociada, productoAsociado = :productoAsociado, costoPromedioProd = :costoPromedioProd, capacidadBodegaProd = :capacidadBodegaProd, puntoReOrden = :puntoReOrden WHERE idAlmacenamientoProducto = :idAlmacenamientoProducto", nativeQuery = true)
        void actualizarAlmacenamientoProducto(@Param("idAlmacenamientoProducto") int idAlmacenamientoProducto,
                        @Param("bodegaAsociada") String bodegaAsociada,
                        @Param("productoAsociado") String productoAsociado,
                        @Param("costoPromedioProd") double costoPromedioProd,
                        @Param("capacidadBodegaProd") int capacidadBodegaProd,
                        @Param("puntoReOrden") int puntoReOrden);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM almacenamiento_productos WHERE idAlmacenamientoProducto = :idAlmacenamientoProducto", nativeQuery = true)
        void eliminarAlmacenamientoProducto(@Param("idAlmacenamientoProducto") int idAlmacenamientoProducto);

        // @Modifying
        // @Query("UPDATE AlmacenamientoProducto ap SET ap.cantidad = ap.cantidad +
        // :cantidad, ap.costoPromedio = :nuevoCostoPromedio WHERE ap.producto.id =
        // :productoId AND ap.bodega.id = :bodegaId")
        // void actualizarInventario(@Param("productoId") Long productoId,
        // @Param("bodegaId") Long bodegaId,
        // @Param("cantidad") int cantidad, @Param("nuevoCostoPromedio") double
        // nuevoCostoPromedio);

}
