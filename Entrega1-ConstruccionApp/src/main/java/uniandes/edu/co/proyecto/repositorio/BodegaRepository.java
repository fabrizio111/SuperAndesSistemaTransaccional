package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Bodega;
import uniandes.edu.co.proyecto.modelo.Ciudad;
import uniandes.edu.co.proyecto.modelo.Producto;
import uniandes.edu.co.proyecto.modelo.Sucursal;

public interface BodegaRepository extends JpaRepository<Bodega, Integer> {
        @Query(value = "SELECT * FROM bodegas", nativeQuery = true)
        Collection<Bodega> darBodegas();

        @Query(value = "SELECT * FROM bodegas WHERE idBodega= :idBodega", nativeQuery = true)
        Bodega darBodega(@Param("idBodega") int idBodega);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO bodegas (idBodega, nombre, tamano, sucursalAtendida) VALUES (secuencia_bodegas.NEXTVAL, :nombre, :tamano, :sucursalAtendida)", nativeQuery = true)
        void insertBodega(@Param("nombre") String nombre, @Param("tamano") int tamano,
                        @Param("sucursalAtendida") Sucursal sucursal);

        @Modifying
        @Transactional
        @Query(value = "UPDATE bodegas SET nombre = :nombre, tamano = :tamano, sucursalAtendida = :sucursalAtendida WHERE idBodega = :idBodega", nativeQuery = true)
        void actualizarBodega(@Param("idBodega") int idBodega, @Param("nombre") String nombre,
                        @Param("tamano") int tamano,
                        @Param("sucursalAtendida") Sucursal sucursalAtendida);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM bodegas WHERE idBodega = :idBodega", nativeQuery = true)
        void eliminarBodega(@Param("idBodega") int idBodega);

        @Query(value = "SELECT B.nombre AS Nombre_Bodega,\r\n " + //
                "(SUM(P.espacio_ocupado) / B.tamano) * 100 AS Porcentaje_Ocupacion\r\n" + //
                "FROM Bodegas B\r\n" + //
                "INNER JOIN\r\n" + //
                "Sucursales S ON B.sucursal_Atendida = S.Id_Sucursal\r\n" + //
                "INNER JOIN Almacenamiento_Productos AP ON AP.id_Bodega = B.id_Bodega\r\n" + //
                "INNER JOIN Productos P ON AP.producto_asociado = P.codigo_barras\r\n"+ //
                "WHERE S.nombre = :nombreSucursal\r\n" + //
                "AND P.codigo_barras IN (:listaProductos)\r\n"+ //
                "GROUP BY B.nombre, B.tamano", nativeQuery = true)
        int mostrarPorcentajeOcupacionBodega(@Param("listaProductos") Collection<Producto> listaProductos,@Param("nombreSucursal") String nombreSucursal);

        

}
