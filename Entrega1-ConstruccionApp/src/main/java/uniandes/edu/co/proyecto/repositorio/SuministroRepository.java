package uniandes.edu.co.proyecto.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Suministro;
import uniandes.edu.co.proyecto.modelo.SuministroPK;

import java.util.Collection;

public interface SuministroRepository extends JpaRepository<Suministro, SuministroPK> {

    @Query(value = "SELECT * FROM suministros", nativeQuery = true)
    Collection<Suministro> darSuministros();

    @Query(value = "SELECT * FROM suministros WHERE producto = :producto AND proveedor = :proveedor", nativeQuery = true)
    Suministro darSuministroPorId(@Param("producto") String producto, @Param("proveedor") Integer proveedor);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM suministros WHERE producto = :producto AND proveedor = :proveedor", nativeQuery = true)
    void eliminarSuministro(@Param("producto") String producto, @Param("proveedor") Integer proveedor);

    @Modifying
    @Transactional
    @Query(value = "UPDATE suministros SET producto = :producto_actualizado, proveedor = :proveedor_actualizado WHERE producto = :producto AND proveedor = :proveedor", nativeQuery = true)
    void actualizarSuministro(@Param("producto") String producto, @Param("proveedor") Integer proveedor, @Param("producto_actualizado") String producto_actualizado, @Param("proveedor_actualizado") Integer proveedor_actualizado);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO suministros (producto, proveedor) VALUES (:producto, :proveedor)", nativeQuery = true)
    void insertarSuministro(@Param("producto") String producto, @Param("proveedor") Integer proveedor);
}