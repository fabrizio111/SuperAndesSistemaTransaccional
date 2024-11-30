package uniandes.edu.co.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import uniandes.edu.co.demo.modelo.Categoria;
import uniandes.edu.co.demo.modelo.Producto;

public interface CategoriaRepository extends MongoRepository<Categoria, Integer> {

    // Consultar todos las categorias
    @Query(value = "{}")
    List<Categoria> buscarTodasLasCategorias();

    // Consultar categoria por su ID
    @Query("{_id: ?0}")
    List<Categoria> buscarPorId(int idCategoria);

    // Crear una nueva categoria
    @Query("{ $insert: { _id: ?0, nombre: ?1, descripcion: ?2, almacenamiento: ?3, perecedero: ?4, productos: ?5 } }")
    void insertarCategoria(int idCategoria, String nombre, String descripcion, String almacenamiento,
            Boolean perecedero, List<Producto> productos);

    // Actualizar un categoria por su ID
    @Query("{ _id: ?0 }")
    @Update("{ $set: { nombre: ?1, descripcion: ?2, almacenamiento: ?3, perecedero: ?4, productos: ?5 }}")
    void actualizarCategoria(int idCategoria, String nombre, String descripcion, String almacenamiento,
            Boolean perecedero, List<Producto> productos);

    // Eliminar un categoria por su ID
    @Query(value = "{_id: ?0}", delete = true)
    void eliminarCategoriaPorId(int idCategoria);

    // Obtener todas los productos de una categoria por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'productos': 1 }")
    List<Categoria> obtenerProductosPorCategoria(int idProducto);

}
