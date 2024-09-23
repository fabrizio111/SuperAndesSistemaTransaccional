package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor, Integer> {
    @Query(value = "SELECT * FROM proveedores", nativeQuery = true)
    Collection<Proveedor> darProveedores();

    @Query(value = "SELECT * FROM proveedores WHERE NIT= :NIT", nativeQuery = true)
    Proveedor darProveedor(@Param("NIT") int NIT);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO proveedores (NIT, nombre, direccion, telefonoContacto) VALUES (:NIT, :nombre, :direccion, :telefonoContacto)", nativeQuery = true)
    void insertProveedor(@Param("NIT") int NIT, @Param("nombre") String nombre, @Param("direccion") String direccion,
            @Param("telefonoContacto") String telefonoContacto);

    @Modifying
    @Transactional
    @Query(value = "UPDATE proveedores SET nombre = :nombre, direccion = :direccion, telefonoContacto = :telefonoContacto WHERE NIT = :NIT", nativeQuery = true)
    void actualizarProveedor(@Param("NIT") int NIT, @Param("nombre") String nombre,
            @Param("direccion") String direccion, @Param("telefonoContacto") String telefonoContacto);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM proveedores WHERE NIT = :NIT", nativeQuery = true)
    void eliminarProveedor(@Param("NIT") int NIT);
}
