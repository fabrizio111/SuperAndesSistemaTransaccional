package uniandes.edu.co.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.mongodb.repository.Update;

import uniandes.edu.co.demo.modelo.Bodega;
import uniandes.edu.co.demo.modelo.Sucursal;

public interface SucursalRepository extends MongoRepository<Sucursal, Integer> {

    // Consultar todas las sucursales
    @Query(value = "{}")
    List<Sucursal> buscarTodasLasSucursales();

    // Consultar sucursal por su ID
    @Query("{_id: ?0}")
    List<Sucursal> buscarPorId(int idSucursal);

    // Crear una nueva sucursal
    @Query("{ $insert: { _id: ?0, nombre: ?1, tamano: ?2, direccion: ?3, telefono: ?4, ciudadUbicada: ?5, bodegas: ?6 } }")
    void insertarSucursal(int idSucursal, String nombre, int tamano, String direccion, String telefono,
            String ciudadUbicada, List<Bodega> bodegas);

    // Actualizar una sucursal por su ID
    @Query("{ _id: ?0 }")
    @Update("{ $set: { nombre: ?1, tamano: ?2, direccion: ?3, telefono: ?4, ciudadUbicada: ?5, bodegas: ?6 }}")
    void actualizarSucursal(int idSucursal, String nombre, int tamano, String direccion, String telefono,
            String ciudadUbicada, List<Bodega> bodegas);

    // Eliminar una sucursal por su ID
    @Query(value = "{_id: ?0}", delete = true)
    void eliminarSucursalPorId(int idSucursal);

    // Obtener todas las bodegas de una sucursal por su ID
    @Query(value = "{_id: ?0}", fields = "{ 'bodegas': 1 }")
    List<Sucursal> obtenerBodegasPorSucursal(int id);

}
