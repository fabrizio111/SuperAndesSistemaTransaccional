package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Proveedor;
import uniandes.edu.co.proyecto.modelo.Suministro;
import uniandes.edu.co.proyecto.modelo.SuministroPK;

public interface SuministroRepository extends JpaRepository<Suministro, SuministroPK> {
    @Query(value = "SELECT * FROM suministros", nativeQuery = true)
    Collection<Suministro> darSuministros();

    @Query(value = "SELECT * FROM suministros WHERE idSuministro= :idSuministro", nativeQuery = true)
    Suministro darSuministro(@Param("idSuministro") int idSuministro);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO suministros (idSuministro, nombre, cantidad, precio, proveedor_NIT) VALUES (secuencia_suministros.NEXTVAL, :nombre, :cantidad, :precio, :proveedor_NIT)", nativeQuery = true)
    void insertSuministro(@Param("nombre") String nombre, @Param("cantidad") Integer cantidad,
            @Param("precio") Integer precio, @Param("proveedor_NIT") Proveedor proveedor);

    @Modifying
    @Transactional
    @Query(value = "UPDATE suministros SET nombre = :nombre, cantidad = :cantidad, precio = :precio, proveedor_NIT = :proveedor_NIT WHERE idSuministro = :idSuministro", nativeQuery = true)
    void actualizarSuministro(@Param("idSuministro") int idSuministro, @Param("nombre") String nombre,
            @Param("cantidad") Integer cantidad, @Param("precio") Integer precio,
            @Param("proveedor_NIT") Proveedor proveedor);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM suministros WHERE idSuministro = :idSuministro", nativeQuery = true)
    void eliminarSuministro(@Param("idSuministro") int idSuministro);

}
