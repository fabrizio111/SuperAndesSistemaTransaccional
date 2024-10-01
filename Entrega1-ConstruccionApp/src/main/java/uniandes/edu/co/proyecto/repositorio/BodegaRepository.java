package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.Sucursal;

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

        @Query(value = "SELECT\r\n" + //
                        "(SUM(e.CANTIDAD_PRESENTACION * ap.CAPACIDAD_BOD_PROD) / b.TAMANO) * 100 AS PORCENTAJE_OCUPACION\r\n" + //
                        "FROM BODEGAS b\r\n" + //
                        "INNER JOIN ALMACENAMIENTO_PRODUCTOS ap ON b.ID_BODEGA = ap.BODEGA_ASOCIADA\r\n" + //
                        "INNER JOIN PRODUCTOS p ON ap.PRODUCTO_ASOCIADO = p.CODIGO_BARRAS\r\n" + //
                        "INNER JOIN EMPAQUES e ON p.CODIGO_BARRAS = e.PROD_CODIGO_BARRAS\r\n" + //
                        "WHERE\r\n" + //
                        "b.SUCURSAL_ATENDIDA = :id_Sucursal\r\n" + //
                        "AND p.CODIGO_BARRAS IN (:lista_Productos)\r\n" + //
                        "GROUP BY\r\n" + //
                        "b.ID_BODEGA,\r\n" + //
                        "b.TAMANO\r\n" + //
                        "ORDER BY\r\n" + //
                        "b.ID_BODEGA", nativeQuery = true)
        int mostrarPorcentajeOcupacionBodega(@Param("lista_Productos") Collection<String> listaProductos,@Param("id_Sucursal") String idSucursal);

}
