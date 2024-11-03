package uniandes.edu.co.proyecto.repositorio;

import java.sql.Date;
import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.AlmacenamientoProducto;
import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.CompraPK;
import uniandes.edu.co.proyecto.modelo.OrdenCompra;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.modelo.RecepcionProducto;

public interface BodegaRepository extends JpaRepository<Bodega, Integer> {
        @Query(value = "SELECT * FROM bodegas", nativeQuery = true)
        Collection<Bodega> darBodegas();

        @Query(value = "SELECT * FROM bodegas WHERE id_Bodega= :idBodega", nativeQuery = true)
        Bodega darBodega(@Param("idBodega") int idBodega);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO bodegas (id_Bodega, nombre, tamano, capacidad_Total, sucursal_Atendida) VALUES (secuencia_bodegas.NEXTVAL, :nombre, :tamano, :capacidadTotal, :sucursalAtendida)", nativeQuery = true)
        void insertBodega(@Param("nombre") String nombre, @Param("tamano") int tamano,
                        @Param("capacidadTotal") int capacidadTotal,
                        @Param("sucursalAtendida") int sucursalAtendida);

        @Modifying
        @Transactional
        @Query(value = "UPDATE bodegas SET nombre = :nombre, tamano = :tamano, capacidad_Total= :capacidadTotal, sucursal_Atendida = :sucursalAtendida WHERE id_Bodega = :idBodega", nativeQuery = true)
        void actualizarBodega(@Param("idBodega") int idBodega, @Param("nombre") String nombre,
                        @Param("tamano") int tamano, @Param("capacidadTotal") int capacidadTotal,
                        @Param("sucursalAtendida") int sucursalAtendida);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM bodegas WHERE id_Bodega = :idBodega", nativeQuery = true)
        void eliminarBodega(@Param("idBodega") int idBodega);

        @Query(value = "SELECT b.ID_BODEGA, " +
                        "b.CAPACIDAD_TOTAL, " +
                        "((SUM(ap.CAPACIDAD_BOD_PROD * p.PESO_OCUPADO) / b.CAPACIDAD_TOTAL)/1000000) * 100 AS porcentajeOcupacion "
                        +
                        "FROM BODEGAS b " +
                        "INNER JOIN ALMACENAMIENTO_PRODUCTOS ap ON b.ID_BODEGA = ap.BODEGA_ASOCIADA " +
                        "INNER JOIN PRODUCTOS p ON ap.PRODUCTO_ASOCIADO = p.CODIGO_BARRAS " +
                        "WHERE b.SUCURSAL_ATENDIDA = :idSucursal " +
                        "AND p.CODIGO_BARRAS IN (:listaProductos) " +
                        "GROUP BY b.ID_BODEGA, b.CAPACIDAD_TOTAL " +
                        "ORDER BY b.ID_BODEGA", nativeQuery = true)
        Collection<Object[]> mostrarPorcentajeOcupacionBodega(@Param("listaProductos") List<String> listaProductos,
                        @Param("idSucursal") Integer idSucursal);
        // Clase propia que determine el tipo de retorno esperada. Clase de respuesta,
        // para que pueda guardar lo que esta devolviendo, los atributos mapeados.

        // @Modifying
        // @Transactional
        // @Query("UPDATE AlmacenamientoProducto ap SET ap.cantidad = ap.cantidad +
        // :cantidad, ap.costoPromedio = :nuevoCostoPromedio WHERE ap.producto.id =
        // :productoId AND ap.bodega.id = :bodegaId")
        // void actualizarInventario(@Param("productoId") Long productoId,
        // @Param("bodegaId") Long bodegaId,
        // @Param("cantidad") int cantidad, @Param("nuevoCostoPromedio") double
        // nuevoCostoPromedio);

        @Modifying
        @Transactional
        @Query("UPDATE OrdenCompra o SET o.estado = 'ENTREGADA' WHERE o.id = :ordenCompraId")
        void actualizarEstadoOrdenCompra(@Param("ordenCompraId") int ordenCompraId);

        @Query(value = "SELECT p.*\r\n" +
                        "FROM PRODUCTOS p\r\n" +
                        "INNER JOIN ALMACENAMIENTO_PRODUCTOS ap ON p.CODIGO_BARRAS = ap.PRODUCTO_ASOCIADO\r\n" +
                        "INNER JOIN BODEGAS b ON ap.BODEGA_ASOCIADA = b.ID_BODEGA\r\n" +
                        "INNER JOIN SUCURSALES s ON b.SUCURSAL_ATENDIDA = s.ID_SUCURSAL\r\n" +
                        "INNER JOIN SUMINISTROS su ON p.CODIGO_BARRAS = su.PRODUCTO_ASOCIADO\r\n" +
                        "WHERE ap.CAPACIDAD_BOD_PROD < ap.PUNTO_RE_ORDEN\r\n" +
                        "AND (:nombreSucursal IS NULL OR s.NOMBRE = :nombreSucursal)\r\n" +
                        "AND (:nombreBodega IS NULL OR b.NOMBRE = :nombreBodega)\r\n" +
                        "AND (:proveedor IS NULL OR su.PROVEEDOR_ASOCIADO = :proveedor)\r\n" +
                        "AND (:categoria IS NULL OR p.CATEGORIA = :categoria)\r\n" +
                        "AND (:fechaExpiracion IS NULL OR p.FECHA_EXPIRACION >= TO_DATE(:fechaExpiracion, 'YYYY-MM-DD'))", nativeQuery = true)
        Collection<Producto> getProductosParaOrdenCompra(@Param("nombreSucursal") String nombreSucursal,
                        @Param("nombreBodega") String nombreBodega,
                        @Param("proveedor") String proveedor,
                        @Param("categoria") String categoria,
                        @Param("fechaExpiracion") String fechaExpiracion);

        // @Modifying
        // @Transactional
        // default void registrarIngresoDeProductos(OrdenCompra ordenCompra, Integer
        // bodegaId,
        // RecepcionProductoRepository recepcionProductoRepository,
        // CompraPK compraPK,
        // AlmacenamientoProductoRepository almacenamientoProductoRepository) {

        // recepcionProductoRepository.insertRecepcionProducto(findById(bodegaId).orElseThrow(),
        // ordenCompra,
        // new Date(bodegaId).toString());

        // ordenCompra.getCompras().forEach(compra -> {
        // Long productoId = (long) ordenCompra.getId();
        // int cantidadIngresada = (int) compra.getCantidadProd();
        // double costoUnitario = compra.getPrecioProd();

        // // Calcular el nuevo costo promedio
        // double nuevoCostoPromedio = calcularNuevoCostoPromedio(productoId,
        // bodegaId.longValue(),
        // cantidadIngresada, costoUnitario,
        // almacenamientoProductoRepository);

        // // Actualizar el inventario
        // actualizarInventario(productoId, bodegaId.longValue(), cantidadIngresada,
        // nuevoCostoPromedio);
        // });

        // actualizarEstadoOrdenCompra(ordenCompra.getId_orden_compra());
        // }

        private double calcularNuevoCostoPromedio(Long productoId, Long bodegaId, int cantidadIngresada,
                        double costoUnitario,
                        AlmacenamientoProductoRepository almacenamientoProductoRepository) {

                AlmacenamientoProducto almacenamientoActual = almacenamientoProductoRepository.findById(null)
                                .orElseThrow();

                int cantidadActual = almacenamientoActual.getcapacidadBodProd();
                double costoPromedioActual = almacenamientoActual.getCostoPromedioProducto();

                double costoTotalActual = cantidadActual * costoPromedioActual;
                double costoTotalIngresado = cantidadIngresada * costoUnitario;

                double nuevoCostoPromedio = (costoTotalActual + costoTotalIngresado)
                                / (cantidadActual + cantidadIngresada);
                return nuevoCostoPromedio;
        }

        @Query(value="select * from bodegas where sucursal_atendida = :id_bodega", nativeQuery = true)
        List<Bodega> darBodegasporSucursal(@Param("id_bodega") int id_bodega);
}
