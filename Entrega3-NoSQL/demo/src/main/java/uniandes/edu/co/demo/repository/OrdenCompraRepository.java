package uniandes.edu.co.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import uniandes.edu.co.demo.modelo.OrdenCompra;
import uniandes.edu.co.demo.modelo.Detalle;
import uniandes.edu.co.demo.modelo.Enumeraciones;

import java.time.LocalDate;

public interface OrdenCompraRepository extends MongoRepository<OrdenCompra, Integer> {

    // Consultar todas las ordenes de compra
    @Query(value = "{}")
    List<OrdenCompra> buscarTodasLasOrdenesDeCompra();

    // Consultar orden de compra por su ID
    @Query("{_id: ?0}")
    List<OrdenCompra> buscarPorId(int idOrdenCompra);

    // Crear una nueva orden de compra
    @Query("{ $insert: { _id: ?0, fecha_creacion: ?1, fecha_esperada: ?2, fecha_entrega: ?3, estado: ?4, detalle: ?5, proveedor: ?6 } }")
    void insertarOrdenCompra(int idOrdenCompra, LocalDate fecha_creacion, LocalDate fecha_esperada,
            LocalDate fecha_entrega,
            Enumeraciones.EstadosOrden estado, List<Detalle> detalle, List<String> proveedor);

    // Actualizar una orden de compra por su ID
    @Query("{ _id: ?0 }")
    @Update("{ $set: { fecha_creacion: ?1, fecha_esperada: ?2, fecha_entrega: ?3, estado: ?4, detalle: ?5, proveedor: ?6 }}")
    void actualizarOrdenCompra(int idOrdenCompra, LocalDate fecha_creacion, LocalDate fecha_esperada,
            LocalDate fecha_entrega,
            Enumeraciones.EstadosOrden estado, List<Detalle> detalle, List<String> proveedor);

    // Eliminar una orden de compra por su ID
    @Query(value = "{_id: ?0}", delete = true)
    void eliminarOrdenCompraPorId(int idOrdenCompra);

    // Obtener todos los detalles de una orden de compra por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'detalle': 1 }")
    List<Detalle> obtenerDetallesPorOrdenCompra(int idOrdenCompra);

    // Obtener todos los proveedores de una orden de compra por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'proveedor': 1 }")
    List<String> obtenerProveedoresPorOrdenCompra(int idOrdenCompra);

}
