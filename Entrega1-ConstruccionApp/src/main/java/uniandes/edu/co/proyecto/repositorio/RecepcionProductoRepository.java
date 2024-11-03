package uniandes.edu.co.proyecto.repositorio;

import java.time.LocalDate;
import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.modelo.RecepcionProducto;
import uniandes.edu.co.proyecto.modelo.RecepcionProductoPK;

public interface RecepcionProductoRepository extends JpaRepository<RecepcionProducto, RecepcionProductoPK> {

        @Query(value = "SELECT * FROM recepciones_productos", nativeQuery = true)
        Collection<RecepcionProducto> darRecepcionProductos();

        @Query(value = "SELECT * FROM recepciones_productos WHERE id_recepcion = :idRecepcion", nativeQuery = true)
        RecepcionProducto darRecepcionProducto(@Param("idRecepcion") int idRecepcion);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO recepciones_productos (BODEGA_ASOCIADA, orden_compra_asociada, fecha) VALUES (:idBodega, :idOrdenCompra, :fecha)", nativeQuery = true)
        void insertRecepcionProducto(@Param("idBodega") int idBodega,
                        @Param("idOrdenCompra") int idOrdenCompra,
                        @Param("fecha") LocalDate fecha);

        @Modifying
        @Transactional
        @Query(value = "UPDATE recepciones_productos SET fecha = :fecha, id_bodega = :idBodega, id_orden_compra = :idOrdenCompra WHERE id_recepcion = :idRecepcion", nativeQuery = true)
        void actualizarRecepcionProducto(@Param("idRecepcion") int idRecepcion, @Param("fecha") String fecha,
                        @Param("idBodega") Bodega idBodega, @Param("idOrdenCompra") OrdenCompra idOrdenCompra);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM recepciones_productos WHERE id_recepcion = :idRecepcion", nativeQuery = true)
        void eliminarRecepcionProducto(@Param("idRecepcion") int idRecepcion);


        @Query(value = """
                        SELECT s.NOMBRE AS nombreSucursal,
                        b.NOMBRE AS nombreBodega,
                        o.ID_ORDEN_COMPRA AS numeroDocumento, 
                        r.FECHA AS fechaRecepcion, 
                        p.NOMBRE AS nombreProveedor
                        FROM RECEPCIONES_PRODUCTOS r
                        JOIN BODEGAS b ON r.bodega_asociada = b.id_bodega
                        JOIN SUCURSALES s ON b.sucursal_atendida = s.id_sucursal
                        JOIN ORDENES_COMPRAS o ON r.orden_compra_asociada = o.id_orden_compra
                        JOIN PROVEEDORES p ON o.proveedor_asociado = p.NIT 
                        WHERE s.id_Sucursal = :idSucursal
                        AND b.id_Bodega = :idBodega
                        AND r.fecha >= SYSDATE - INTERVAL '30' DAY
                        """, nativeQuery = true)
        Collection<Object[]>mostrarDocumentosIngresoProductosABodega(
                @Param("idSucursal") Integer idSucursal,
                @Param("idBodega") Integer idBodega);
                
}
