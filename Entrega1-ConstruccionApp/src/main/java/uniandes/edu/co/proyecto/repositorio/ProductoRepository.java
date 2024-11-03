package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Producto;

public interface ProductoRepository extends JpaRepository<Producto, String> {

        @Query(value = "SELECT * FROM productos", nativeQuery = true)
        Collection<Producto> darProductos();

        @Query(value = "SELECT * FROM productos WHERE codigo_Barras= :codigoBarras", nativeQuery = true)
        Producto darProducto(@Param("codigoBarras") String codigoBarras);

        @Query(value = "SELECT * FROM productos WHERE codigo_Barras = :codigoBarras", nativeQuery = true)
        Collection<Producto> buscarPorCodigoBarras(@Param("codigoBarras") String codigoBarras);

        @Query(value = "SELECT * FROM productos WHERE nombre LIKE '%' || :nombre || '%'", nativeQuery = true)
        Collection<Producto> buscarPorNombre(@Param("nombre") String nombre);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO productos (codigo_Barras, nombre, costo_bodega, precio_unitario, espacio_ocupado, peso_ocupado, fecha_expiracion, categoria) VALUES (:codigoBarras, :nombre, :costoBodega, :precioUnitario, :espacioOcupado, :pesoOcupado, TO_DATE(:fechaExpiracion, 'YYYY-MM-DD'), :categoria)", nativeQuery = true)
        void insertProducto(@Param("codigoBarras") String codigoBarras,
                        @Param("nombre") String nombre,
                        @Param("costoBodega") double costoBodega,
                        @Param("precioUnitario") double precioUnitario,
                        @Param("espacioOcupado") double espacioOcupado,
                        @Param("pesoOcupado") double pesoOcupado,
                        @Param("fechaExpiracion") String fechaExpiracion,
                        @Param("categoria") Integer categoria);

        @Modifying
        @Transactional
        @Query(value = "UPDATE productos SET nombre = :nombre, costo_bodega = :costoBodega, precio_unitario = :precioUnitario, espacio_ocupado = :espacioOcupado, peso_ocupado = :pesoOcupado, fecha_expiracion = TO_DATE(:fechaExpiracion, 'YYYY-MM-DD'), categoria = :categoria WHERE codigo_Barras = :codigoBarras", nativeQuery = true)
        void actualizarProducto(@Param("codigoBarras") String codigoBarras,
                        @Param("nombre") String nombre,
                        @Param("costoBodega") double costoBodega,
                        @Param("precioUnitario") double precioUnitario,
                        @Param("espacioOcupado") double espacioOcupado,
                        @Param("pesoOcupado") double pesoOcupado,
                        @Param("fechaExpiracion") String fechaExpiracion,
                        @Param("categoria") Integer categoria);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM productos WHERE codigo_Barras = :codigoBarras", nativeQuery = true)
        void eliminarProducto(@Param("codigoBarras") String codigoBarras);

        @Query(value = "SELECT p.* FROM PRODUCTOS p " +
                   "INNER JOIN ALMACENAMIENTO_PRODUCTOS ap ON p.CODIGO_BARRAS = ap.PRODUCTO_ASOCIADO " +
                   "INNER JOIN BODEGAS b ON ap.BODEGA_ASOCIADA = b.ID_BODEGA " +
                   "INNER JOIN SUCURSALES s ON b.SUCURSAL_ATENDIDA = s.ID_SUCURSAL " +
                   "INNER JOIN CATEGORIAS c ON p.CATEGORIA = c.CODIGO " +
                   "WHERE p.PRECIO_UNITARIO BETWEEN :precio_min AND :precio_max " +
                   "AND p.FECHA_EXPIRACION >= TO_DATE(:fecha_expiracion_min, 'YYYY-MM-DD') " +
                   "AND (:nombre_Sucursal IS NULL OR s.NOMBRE = :nombre_Sucursal) " +
                   "AND (:categoria IS NULL OR c.NOMBRE = :categoria)"
                   , nativeQuery = true)
    Collection<Producto> mostrarProductosCaracteristicas(@Param("precio_min") Float precio_Min,
                                                         @Param("precio_max") Float precio_Max,
                                                         @Param("fecha_expiracion_min") String fecha_expiracion_min,
                                                         @Param("nombre_Sucursal") String nombre_Sucursal,
                                                         @Param("categoria") String categoria);

        @Query(value = "SELECT \r\n" +
                        "p.*,\r\n" +
                        // "p.NOMBRE AS NOMBRE_PRODUCTO,\r\n" +
                        "ap.* \r\n" +
                        // "ap.PUNTO_RE_ORDEN AS cantidad_minima, \r\n"+
                        // "ap.COSTO_PROM_PROD \r\n" +
                        "FROM PRODUCTOS p\r\n" +
                        "INNER JOIN ALMACENAMIENTO_PRODUCTOS ap ON P.CODIGO_BARRAS = AP.PRODUCTO_ASOCIADO\r\n" +
                        "INNER JOIN BODEGAS b ON AP.BODEGA_ASOCIADA = B.ID_BODEGA\r\n" +
                        "INNER JOIN SUCURSALES s ON B.SUCURSAL_ATENDIDA = S.ID_SUCURSAL\r\n" +
                        "WHERE S.NOMBRE = :nombreSucursal\r\n" +
                        "AND B.NOMBRE = :nombreBodega", nativeQuery = true)
        Collection<Producto> mostrarInventarioBodega(@Param("nombreSucursal") String nombreSucursal,
                        @Param("nombreBodega") String nombreBodega);

        @Query(value = "SELECT p.*\r\n" +
        // "P.NOMBRE AS nombre_producto,\r\n"+
        // "b.ID_BODEGA, \r\n" +
        // "s.ID_SUCURSAL,\r\n" +
        // "S.NOMBRE AS nombre_sucursal,\r\n" +
        // "ap.CAPACIDAD_BOD_PROD,\r\n"+
        // "ap.PUNTO_RE_ORDEN,\r\n" +
        // "su.PROVEEDOR_ASOCIADO \r\n" +
                        "FROM Productos p\r\n" +
                        "INNER JOIN Almacenamiento_Productos ap ON p.CODIGO_BARRAS = ap.PRODUCTO_ASOCIADO\r\n" +
                        "INNER JOIN Bodegas b ON ap.BODEGA_ASOCIADA = b.ID_BODEGA\r\n" +
                        "INNER JOIN Sucursales s ON b.SUCURSAL_ATENDIDA = s.ID_SUCURSAL\r\n" +
                        "INNER JOIN Suministros su ON p.CODIGO_BARRAS = su.PRODUCTO_ASOCIADO\r\n" +
                        "WHERE ap.CAPACIDAD_BOD_PROD < ap.PUNTO_RE_ORDEN", nativeQuery = true)
        Collection<Producto> mostrarProductosOrdenCompra();

}
