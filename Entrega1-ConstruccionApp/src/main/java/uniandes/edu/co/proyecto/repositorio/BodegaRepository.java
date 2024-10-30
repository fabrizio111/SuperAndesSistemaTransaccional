package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Bodega;

public interface BodegaRepository extends JpaRepository<Bodega, Integer> {
        @Query(value = "SELECT * FROM bodegas", nativeQuery = true)
        Collection<Bodega> darBodegas();

        @Query(value = "SELECT * FROM bodegas WHERE id_Bodega= :idBodega", nativeQuery = true)
        Bodega darBodega(@Param("idBodega") int idBodega);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO bodegas (id_Bodega, nombre, tamano, capacidad_Total, sucursal_Atendida) VALUES (secuencia_bodegas.NEXTVAL, :nombre, :tamano, :capacidadTotal, :sucursalAtendida)", nativeQuery = true)
        void insertBodega(@Param("nombre") String nombre, @Param("tamano") int tamano,
                        @Param("capacidadTotal") int capacidadTotal,
                        @Param("sucursalAtendida") int sucursalAtendida);

        @Modifying
        @Transactional
        @Query(value = "UPDATE bodegas SET nombre = :nombre, tamano = :tamano, capacidad_Total= :capacidadTotal, sucursal_Atendida = :sucursalAtendida WHERE id_Bodega = :idBodega", nativeQuery = true)
        void actualizarBodega(@Param("idBodega") int idBodega, @Param("nombre") String nombre,
                        @Param("tamano") int tamano, @Param("capacidadTotal") int capacidadTotal,
                        @Param("sucursalAtendida") int sucursalAtendida);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM bodegas WHERE id_Bodega = :idBodega", nativeQuery = true)
        void eliminarBodega(@Param("idBodega") int idBodega);

        @Query(value = "SELECT b.ID_BODEGA, " +
                        "b.CAPACIDAD_TOTAL, " +
                        "((SUM(ap.CAPACIDAD_BOD_PROD * p.PESO_OCUPADO) / b.CAPACIDAD_TOTAL)/1000000) * 100 AS porcentajeOcupacion "
                        +
                        "FROM BODEGAS b " +
                        "INNER JOIN ALMACENAMIENTO_PRODUCTOS ap ON b.ID_BODEGA = ap.BODEGA_ASOCIADA " +
                        "INNER JOIN PRODUCTOS p ON ap.PRODUCTO_ASOCIADO = p.CODIGO_BARRAS " +
                        "WHERE b.SUCURSAL_ATENDIDA = :idSucursal " +
                        "AND p.CODIGO_BARRAS IN (:listaProductos) " +
                        "GROUP BY b.ID_BODEGA, b.CAPACIDAD_TOTAL " +
                        "ORDER BY b.ID_BODEGA", nativeQuery = true)
        Collection<Object[]> mostrarPorcentajeOcupacionBodega(@Param("listaProductos") List<String> listaProductos,
                        @Param("idSucursal") Integer idSucursal);
        // Clase propia que determine el tipo de retorno esperada. Clase de respuesta,
        // para que pueda guardar lo que esta devolviendo, los atributos mapeados.

}
