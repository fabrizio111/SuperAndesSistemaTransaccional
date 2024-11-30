package uniandes.edu.co.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import uniandes.edu.co.demo.modelo.Bodega;
import uniandes.edu.co.demo.modelo.OrdenCompra;

public interface BodegaRepository extends MongoRepository<Bodega, Integer> {

    // Consultar todos las bodegas
    @Query(value = "{}")
    List<Bodega> buscarTodosLosBares();

    // Consultar bodega por su ID
    @Query("{_id: ?0}")
    List<Bodega> buscarPorId(int id);

    // Crear una nueva bodega
    @Query("{ $insert: { _id: ?0, nombre: ?1, ciudad: ?2, presupuesto: ?3, cant_sedes: ?4, oferta_bebidas: ?5 } }")
    void insertarBodega(int id, String nombre, String ciudad, String presupuesto, int cant_sedes,
            List<Bodega> oferta_bebidas);

    // Actualizar un bar por su ID
    @Query("{ _id: ?0 }")
    @Update("{ $set: { nombre: ?1, ciudad: ?2, presupuesto: ?3, cant_sedes: ?4, oferta_bebidas: ?5 }}")
    void actualizarBar(int id, String nombre, String ciudad, String presupuesto, int cant_sedes,
            List<Bodega> oferta_bebidas);

    // Eliminar un bar por su ID
    @Query(value = "{_id: ?0}", delete = true)
    void eliminarBarPorId(int id);

    // Obtener todas las bebidas de un bar por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'oferta_bebidas': 1 }")
    List<Bodega> obtenerBebidasPorBar(int id);

}
