package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestParam;

import uniandes.edu.co.proyecto.modelo.Categoria;
import uniandes.edu.co.proyecto.modelo.Producto;

public interface ProductoRepository extends JpaRepository<Producto, String> {

        @Query(value = "SELECT * FROM productos", nativeQuery = true)
        Collection<Producto> darProductos();

        @Query(value = "SELECT * FROM productos WHERE codigoBarras= :codigoBarras", nativeQuery = true)
        Producto darProducto(@Param("codigoBarras") String codigoBarras);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO productos (codigoBarras, nombre, costoBodega, precioUnitario, presentacion, especificacionEmpaque, espacioOcupado, pesoOcupado, fechaExpiracion, categoria) VALUES (:codigoBarras, :nombre, :costoBodega, :precioUnitario, :presentacion, :especificacionEmpaque, :espacioOcupado, :pesoOcupado, :fechaExpiracion, :categoria)", nativeQuery = true)
        void insertProducto(@Param("nombre") String nombre,
                        @Param("costoBodega") double costoBodega, @Param("precioUnitario") double precioUnitario,
                        @Param("espacioOcupado") String espacioOcupado, @Param("pesoOcupado") String pesoOcupado,
                        @Param("fechaExpiracion") String fechaExpiracion, @Param("categoria") Categoria categoria);

        @Modifying
        @Transactional
        @Query(value = "UPDATE productos SET nombre = :nombre, costoBodega = :costoBodega, precioUnitario = :precioUnitario, presentacion = :presentacion, especificacionEmpaque = :especificacionEmpaque, espacioOcupado = :espacioOcupado, pesoOcupado = :pesoOcupado, fechaExpiracion = :fechaExpiracion, categoria = :categoria WHERE codigoBarras = :codigoBarras", nativeQuery = true)
        void actualizarProducto(@Param("codigoBarras") String codigoBarras, @Param("nombre") String nombre,
                        @Param("costoBodega") double d, @Param("precioUnitario") double e,
                        @Param("espacioOcupado") String espacioOcupado, @Param("pesoOcupado") String pesoOcupado,
                        @Param("fechaExpiracion") String fechaExpiracion, @Param("categoria") Categoria categoria);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM productos WHERE codigoBarras = :codigoBarras", nativeQuery = true)
        void eliminarProducto(@Param("codigoBarras") String codigoBarras);

        @Query(value = "SELECT P.*" +
                        "C.Nombre AS Categoria \r\n" +
                        "FROM Productos P \r\n" +
                        "INNER JOIN Categorias C ON P.categoria = C.codigo_categorias\r\n" +
                        "WHERE P.precio_unitario BETWEEN :precio_min AND :precio_max\r\n" +
                        "AND P.fecha_expiracion >= :fecha_expiracion_min\r\n" + 
                        "AND EXISTS (\r\n" +
                        "SELECT 1\r\n" +
                        "FROM Almacenamiento_Productos AP\r\n" +
                        "INNER JOIN Bodegas B ON BP.Bodega_asociada = B.id_Bodega\r\n" +
                        "INNER JOIN Sucursales S ON B.Sucursal_atendida = S.id_Sucursal\r\n" +
                        "WHERE AP.producto_asociado = P.codigo_barras\r\n"+
                        "AND S.nombre = :nombreSucursal", nativeQuery = true)
        Collection<Producto> mostrarProductosCaracteristicas(@Param("precio_min") float precio_min,
                                                             @Param("precio_max") float precio_max,
                                                             @Param("fecha_expiracion_min") String fecha_expiracion_min,
                                                             @Param("nombreSucursal") String nombreSucursal);

        @Query(value = "SELECT P.Nombre AS Producto,"+
                        "P.Codigo_Barras AS IDProducto,"+
                        "B.Nombre AS NombreBodega, " +
                        "S.Nombre AS NombreSucursal," +
                        "PR.Nombre AS Proveedor," +
                        "AP.capacidad_bodega_prod AS CantidadActual,"+
                        "AP.punto_Re_Orden AS CantidadMinima" +
                        "FROM Productos P" +
                        "INNER JOIN Almacenamiento_Productos AP ON P.CodigoBarras = AP.producto_asociado"+
                        "INNER JOIN Bodegas B ON AP.Bodega_asociada = B.id_Bodega" +
                        "INNER JOIN Sucursales S ON B.sucursal_atendida = S.id_Sucursal" +
                        "INNER JOIN Productos_Suministrados PS ON P.CodigoBarras = PS.producto_asociado"+
                        "INNER JOIN Proveedores PR ON PS.Proveedor_asociado = PR.NIT"+
                        "WHERE AP.capacidad_bodega_prod < AP.punto_Re_Orden", nativeQuery=true)
        Collection<Producto> mostrarProductosOrdenCompra();
        

}
