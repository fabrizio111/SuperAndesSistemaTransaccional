package uniandes.edu.co.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import uniandes.edu.co.demo.modelo.Producto;

public interface ProductoRepository extends MongoRepository<Producto, Integer> {

    // Consultar todos los productos
    @Query(value = "{}")
    List<Producto> buscarTodosLosProductos();

    // Consultar producto por su ID
    @Query("{_id: ?0}")
    List<Producto> buscarProductoPorId(int idProducto);

    // Crear un nuevo producto
    @Query("{ $insert: { _id: ?0, nombre: ?1, costoBodega: ?2, precioUnitario: ?3, presentacion: ?4, cantidadPresentacion: ?5, unidadMedida: ?6, empacado: ?7, fechaExpiracion: ?8, codigoBarras: ?9, proveedor; ?10, bodega: ?11, sucursal: ?12 } }")
    void insertarProducto(int idProducto, String nombre, Integer costoBodega, Integer precioUnitario,
            String presentacion, Integer cantidadPresentacion, String unidadMedida, String empacado,
            String fechaExpiracion, String codigoBarras, List<String> proveedor, List<String> bodega,
            List<String> sucursal);

    // Actualizar un producto por su ID
    @Query("{ _id: ?0 }")
    @Update("{ $set: { nombre: ?1, costoBodega: ?2, precioUnitario: ?3, presentacion: ?4, cantidadPresentacion: ?5, unidadMedida: ?6, empacado: ?7, fechaExpiracion: ?8, codigoBarras: ?9, proveedor; ?10, bodega: ?11, sucursal: ?12 }}")
    void actualizarProducto(int idProducto, String nombre, Integer costoBodega, Integer precioUnitario,
            String presentacion, Integer cantidadPresentacion, String unidadMedida, String empacado,
            String fechaExpiracion, String codigoBarras, List<String> proveedor, List<String> bodega,
            List<String> sucursal);

    // Eliminar un producto por su ID
    @Query(value = "{_id: ?0}", delete = true)
    void eliminarProductoPorId(int idProducto);

    // Obtener la cantidad de un producto por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'cantidad': 1 }")
    int obtenerCantidadPorProducto(int idProducto);

    // Obtener el proveedor de un producto por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'proveedor': 1 }")
    String obtenerProveedorPorProducto(int idProducto);

    // Obtener la bodega de un producto por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'bodega': 1 }")
    String obtenerBodegaPorProducto(int idProducto);

    // Obtener la sucursal de un producto por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'sucursal': 1 }")
    String obtenerSucursalPorProducto(int idProducto);

}
