package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Empaque;
import uniandes.edu.co.proyecto.modelo.EmpaquePK;

//Revisar si si es con EmpaquePK o con Integer
public interface EmpaqueRepository extends JpaRepository<Empaque, EmpaquePK> {
        @Query(value = "SELECT * FROM empaques", nativeQuery = true)
        Collection<Empaque> darEmpaques();

        @Query(value = "SELECT * FROM empaques WHERE prod_codigo_barras= :prod_codigo_barras", nativeQuery = true)
        Empaque darEmpaque(@Param("prod_codigo_barras") int prod_codigo_barras);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO empaques (prod_codigo_barras, presentacion, cantidadPresentacion, unidadMedida) VALUES (secuencia_empaques.NEXTVAL, :presentacion, :cantidadPresentacion, :unidadMedida)", nativeQuery = true)
        void insertEmpaque(@Param("presentacion") String presentacion,
                        @Param("cantidadPresentacion") int cantidadPresentacion,
                        @Param("unidadMedida") String unidadMedida);

        @Modifying
        @Transactional
        @Query(value = "UPDATE empaques SET presentacion = :presentacion, cantidadPresentacion = :cantidadPresentacion, unidadMedida = :unidadMedida WHERE prod_codigo_barras = :prod_codigo_barras", nativeQuery = true)
        void actualizarEmpaque(@Param("prod_codigo_barras") int prod_codigo_barras,
                        @Param("presentacion") String presentacion,
                        @Param("cantidadPresentacion") int cantidadPresentacion,
                        @Param("unidadMedida") String unidadMedida);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM empaques WHERE prod_codigo_barras = :prod_codigo_barras", nativeQuery = true)
        void eliminarEmpaque(@Param("prod_codigo_barras") int prod_codigo_barras);

}
