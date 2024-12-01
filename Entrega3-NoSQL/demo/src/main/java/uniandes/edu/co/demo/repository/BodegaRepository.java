package uniandes.edu.co.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import uniandes.edu.co.demo.modelo.Bodega;
import uniandes.edu.co.demo.modelo.OrdenCompra;
import uniandes.edu.co.demo.modelo.Inventario;

public interface BodegaRepository extends MongoRepository<Bodega, Integer> {

        // Consultar todos las bodegas
        @Query(value = "{}")
        List<Bodega> buscarTodasLasBodegas();

        // Consultar bodega por su ID
        @Query("{_id: ?0}")
        List<Bodega> buscarPorId(int idBodega);

        // Crear una nueva bodega
        @Query("{ $insert: { _id: ?0, nombre: ?1, tamano: ?2, cantidadMinimaReq: ?3, inventarios: ?4, ordenes_compras: ?5 } }")
        void insertarBodega(int idBodega, String nombre, int tamano, int cantidadMinimaReq,
                        List<Inventario> inventarios, List<OrdenCompra> ordenes_compras);

        // Actualizar un bodega por su ID
        @Query("{ _id: ?0 }")
        @Update("{ $set: { nombre: ?1, tamano: ?2, cantidadMinimaReq: ?3, inventarios: ?4, ordenes_compras: ?5 }}")
        void actualizarBodega(int idBodega, String nombre, int tamano, int cantidadMinimaReq,
                        List<Inventario> inventarios, List<OrdenCompra> ordenes_compras);

        // Eliminar un bodega por su ID
        @Query(value = "{_id: ?0}", delete = true)
        void eliminarBodegaPorId(int idBodega);

        // Obtener todas las ordenes de compra de una bodega por su ID
        @Query(value = "{_id: ?0}", fields = "{ 'inventarios': 1 }")
        List<Bodega> obtenerInventariosPorBar(int id);

        // Obtener todas las ordenes de compra de una bodega por su ID
        @Query(value = "{_id: ?0}", fields = "{ 'ordenes_compras': 1 }")
        List<Bodega> obtenerOrdenesComprasPorBar(int id);

}
