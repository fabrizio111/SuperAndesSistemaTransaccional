package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Compra;
import uniandes.edu.co.proyecto.modelo.CompraPK;

public interface CompraRepository extends JpaRepository<Compra, CompraPK> {

    @Query(value = "SELECT * FROM compras", nativeQuery = true)
    Collection<Compra> darComprasProductos();

    @Query(value = "SELECT * FROM compras WHERE productos_id = :productos_id AND orden_compra_asociada = :orden_compra_asociada", nativeQuery = true)
    Compra darCompra(@Param("productos_id") String productos_id,
                     @Param("orden_compra_asociada") int orden_compra_asociada);

    @Query(value= "SELECT * FROM compras WHERE orden_compra_asociada = :orden_compra_asociada", nativeQuery = true)
    List<Compra> darCompraPorOrdenCompra(@Param("orden_compra_asociada") int orden_compra_asociada);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO compras (productos_id, orden_compra_asociada, cantidad_Prod, precio_Prod) VALUES (:productos_id, :orden_compra_asociada, :cantidad_Prod, :precio_Prod)", nativeQuery = true)
    void insertCompra(@Param("productos_id") String productos_id,
                      @Param("orden_compra_asociada") int orden_compra_asociada,
                      @Param("cantidad_Prod") float cantidad_Prod,
                      @Param("precio_Prod") float precio_Prod);

    @Modifying
    @Transactional
    @Query(value = "UPDATE compras SET  productos_id = :productos_id, orden_compra_asociada = :orden_compra_asociada, cantidad_Prod = :cantidad_Prod, precio_Prod = :precio_Prod WHERE productos_id = :productos_id AND orden_compra_asociada = :orden_compra_asociada", nativeQuery = true)
    void actualizarCompra(@Param("productos_id") String productos_id,
                          @Param("orden_compra_asociada") int orden_compra_asociada,
                          @Param("cantidad_Prod") float cantidad_Prod,
                          @Param("precio_Prod") float precio_Prod);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM compras WHERE productos_id = :productos_id AND orden_compra_asociada = :orden_compra_asociada", nativeQuery = true)
    void eliminarCompra(@Param("productos_id") String productos_id,
                        @Param("orden_compra_asociada") int orden_compra_asociada);
}
