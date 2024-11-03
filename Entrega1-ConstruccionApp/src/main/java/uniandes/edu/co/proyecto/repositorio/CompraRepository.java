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
    Collection<Compra> darCompras();

    @Query(value = "SELECT * FROM compras WHERE id_compra= :id_compra", nativeQuery = true)
    Compra darCompra(@Param("id_compra") int id_compra);

    @Query(value= "SELECT * FROM compras where orden_compra_asociada = :id_orden_compra", nativeQuery = true)
    List<Compra> darCompraPorOrdenCompra(@Param("id_orden_compra")int id_orden);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO compras (id_compra, cantidadProd, precioProd) VALUES (secuencia_compras.NEXTVAL, :cantidadProd, :precioProd)", nativeQuery = true)
    void insertCompra(@Param("cantidadProd") float cantidadProd, @Param("precioProd") float precioProd);

    @Modifying
    @Transactional
    @Query(value = "UPDATE compras SET cantidadProd = :cantidadProd, precioProd = :precioProd WHERE id_compra = :id_compra", nativeQuery = true)
    void actualizarCompra(@Param("id_compra") int id_compra, @Param("cantidadProd") float cantidadProd,
            @Param("precioProd") float precioProd);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM compras WHERE id_compra = :id_compra", nativeQuery = true)
    void eliminarCompra(@Param("id_compra") int id_compra);

}
