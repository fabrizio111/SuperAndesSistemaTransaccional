package uniandes.edu.co.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import uniandes.edu.co.demo.modelo.Proveedor;

public interface ProveedorRepository extends MongoRepository<Proveedor, Integer> {

    // Consultar todos los proveedores utilizando una consulta nativa de MongoDB
    @Query("{}")
    List<Proveedor> buscarTodosLosProveedores();

    // Consultar proveedor por su ID
    @Query("{_id: ?0}")
    Proveedor buscarProveedorPorId(int idProveedor);

    // Crear un nuevo proveedor
    @Query("{ $insert: { _id: ?0, nombre: ?1, nit: ?2, direccion: ?3, nombreContacto: ?4, telefonoContacto: ?5, productos: ?6 } }")
    void insertarProveedor(int idProveedor, Integer nit, String nombre, String direccion, String nombreContacto,
            String telefonoContacto, List<String> productos);

    // Actualizar un proveedor por su ID
    @Query("{ _id: ?0 }")
    @Update("{ $set: { nombre: ?1, nit: ?2, direccion: ?3, nombreContacto: ?4, telefonoContacto: ?5, productos: ?6 }}")
    void actualizarProveedor(int idProveedor, String nombre, Integer nit, String direccion, String nombreContacto,
            String telefonoContacto, List<String> productos);

    // Eliminar un proveedor por su ID
    @Query(value = "{_id: ?0}", delete = true)
    void eliminarProveedorPorId(int idProveedor);

    // Obtener el nombre de un proveedor por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'nombre': 1 }")
    String obtenerNombrePorProveedor(int idProveedor);

    // Obtener los productos de un proveedor por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'productos': 1 }")
    List<String> obtenerProductosPorProveedor(int idProveedor);

}
