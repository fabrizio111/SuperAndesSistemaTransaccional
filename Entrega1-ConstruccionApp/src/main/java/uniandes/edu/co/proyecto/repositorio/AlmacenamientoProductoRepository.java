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

        @Query(value = "SELECT * FROM almacenamiento_producto", nativeQuery = true)
        Collection<AlmacenamientoProducto> darAlmacenamientoProductos();

        @Query(value = "SELECT * FROM almacenamiento_producto WHERE idAlmacenamientoProducto= :idAlmacenamientoProducto", nativeQuery = true)
        AlmacenamientoProducto darAlmacenamientoProducto(
                        @Param("idAlmacenamientoProducto") int idAlmacenamientoProducto);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO almacenamiento_producto (idAlmacenamientoProducto, bodegaAsociada, productoAsociado, costoPromedioProd, capacidadBodegaProd, puntoReOrden) VALUES (secuencia_almacenamiento_producto.NEXTVAL, :bodegaAsociada, :productoAsociado, :costoPromedioProd, :capacidadBodegaProd, :puntoReOrden)", nativeQuery = true)
        void insertAlmacenamientoProducto(@Param("bodegaAsociada") int i,
                        @Param("productoAsociado") Bodega bodega,
                        @Param("costoPromedioProd") double costoPromedioProd,
                        @Param("capacidadBodegaProd") int capacidadBodegaProd,
                        @Param("puntoReOrden") Producto producto);

        @Modifying
        @Transactional
        @Query(value = "UPDATE almacenamiento_producto SET bodegaAsociada = :bodegaAsociada, productoAsociado = :productoAsociado, costoPromedioProd = :costoPromedioProd, capacidadBodegaProd = :capacidadBodegaProd, puntoReOrden = :puntoReOrden WHERE idAlmacenamientoProducto = :idAlmacenamientoProducto", nativeQuery = true)
        void actualizarAlmacenamientoProducto(@Param("idAlmacenamientoProducto") int idAlmacenamientoProducto,
                        @Param("bodegaAsociada") String bodegaAsociada,
                        @Param("productoAsociado") String productoAsociado,
                        @Param("costoPromedioProd") double costoPromedioProd,
                        @Param("capacidadBodegaProd") int capacidadBodegaProd, @Param("puntoReOrden") int puntoReOrden);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM almacenamiento_producto WHERE idAlmacenamientoProducto = :idAlmacenamientoProducto", nativeQuery = true)
        void eliminarAlmacenamientoProducto(@Param("idAlmacenamientoProducto") int idAlmacenamientoProducto);

        void insertAlmacenamientoProducto(int puntoReorden, Bodega bodega, float costoPromedioProducto, int i);

}
