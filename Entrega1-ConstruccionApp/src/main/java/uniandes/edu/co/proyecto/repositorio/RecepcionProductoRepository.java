package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.RecepcionProducto;
import uniandes.edu.co.proyecto.modelo.RecepcionProductoPK;

public interface RecepcionProductoRepository extends JpaRepository<RecepcionProducto, RecepcionProductoPK> {

    @Query(value = "SELECT * FROM recepcion_productos", nativeQuery = true)
    Collection<RecepcionProducto> darRecepcionProductos();

    @Query(value = "SELECT * FROM recepcion_productos WHERE idRecepcion= :idRecepcion", nativeQuery = true)
    RecepcionProducto darRecepcionProducto(@Param("idRecepcion") int idRecepcion);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO recepcion_productos (idRecepcion, fecha, cantidad, producto_idProducto, proveedor_NIT) VALUES (secuencia_recepcion_productos.NEXTVAL, :fecha, :cantidad, :producto_idProducto, :proveedor_NIT)", nativeQuery = true)
    void insertRecepcionProducto(@Param("fecha") String fecha, @Param("cantidad") Integer cantidad,
            @Param("producto_idProducto") Integer producto_idProducto, @Param("proveedor_NIT") Integer proveedor_NIT);

    @Modifying
    @Transactional
    @Query(value = "UPDATE recepcion_productos SET fecha = :fecha, cantidad = :cantidad, producto_idProducto = :producto_idProducto, proveedor_NIT = :proveedor_NIT WHERE idRecepcion = :idRecepcion", nativeQuery = true)
    void actualizarRecepcionProducto(@Param("idRecepcion") int idRecepcion, @Param("fecha") String fecha,
            @Param("cantidad") Integer cantidad, @Param("producto_idProducto") Integer producto_idProducto,
            @Param("proveedor_NIT") Integer proveedor_NIT);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM recepcion_productos WHERE idRecepcion = :idRecepcion", nativeQuery = true)
    void eliminarRecepcionProducto(@Param("idRecepcion") int idRecepcion);

}
