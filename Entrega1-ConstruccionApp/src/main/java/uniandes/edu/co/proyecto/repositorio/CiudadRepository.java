package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Ciudad;

public interface CiudadRepository extends JpaRepository<Ciudad, Integer> {

    @Query(value = "SELECT * FROM ciudades ORDER BY codigo_ciudad", nativeQuery = true)
    Collection<Ciudad> darCiudades();

    @Query(value = "SELECT * FROM ciudades WHERE codigo_Ciudad= :codigo_Ciudad", nativeQuery = true)
    Ciudad darCiudad(@Param("codigo_Ciudad") int codigo_Ciudad);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO ciudades (codigo_ciudad, nombre) VALUES (secuencia_ciudades.NEXTVAL, :nombre)", nativeQuery = true)
    void insertCiudad(@Param("nombre") String nombre);

    @Modifying
    @Transactional
    @Query(value = "UPDATE ciudades SET nombre = :nombre WHERE codigo_ciudad = :codigo_ciudad", nativeQuery = true)
    void actualizarCiudad(@Param("codigo_ciudad") int codigo_ciudad, @Param("nombre") String nombre);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM ciudades WHERE codigo_ciudad = :codigo_ciudad", nativeQuery = true)
    void eliminarCiudad(@Param("codigo_ciudad") int codigo_ciudad);
}
