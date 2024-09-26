package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Enumeraciones;

public interface EnumeracionesRepository extends JpaRepository<Enumeraciones, Integer> {

    @Query(value = "SELECT * FROM enumeraciones", nativeQuery = true)
    Collection<Enumeraciones> darEnumeraciones();

    @Query(value = "SELECT * FROM enumeraciones WHERE idEnumeracion= :idEnumeracion", nativeQuery = true)
    Enumeraciones darEnumeracion(@Param("idEnumeracion") int idEnumeracion);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO enumeraciones (idEnumeracion, nombre, descripcion) VALUES (secuencia_enumeraciones.NEXTVAL, :nombre, :descripcion)", nativeQuery = true)
    void insertEnumeracion(@Param("nombre") String nombre, @Param("descripcion") String descripcion);

    @Modifying
    @Transactional
    @Query(value = "UPDATE enumeraciones SET nombre = :nombre, descripcion = :descripcion WHERE idEnumeracion = :idEnumeracion", nativeQuery = true)
    void actualizarEnumeracion(@Param("idEnumeracion") int idEnumeracion, @Param("nombre") String nombre,
            @Param("descripcion") String descripcion);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM enumeraciones WHERE idEnumeracion = :idEnumeracion", nativeQuery = true)
    void eliminarEnumeracion(@Param("idEnumeracion") int idEnumeracion);

}
