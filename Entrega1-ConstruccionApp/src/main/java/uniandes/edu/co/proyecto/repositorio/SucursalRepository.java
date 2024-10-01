package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Ciudad;
import uniandes.edu.co.proyecto.modelo.Sucursal;

public interface SucursalRepository extends JpaRepository<Sucursal, Integer> {

        @Query(value = "SELECT * FROM sucursales", nativeQuery = true)
        Collection<Sucursal> darSucursales();

        @Query(value = "SELECT * FROM sucursales WHERE id_Sucursal= :id_Sucursal", nativeQuery = true)
        Sucursal darSucursal(@Param("id_Sucursal") int id_Sucursal);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO sucursales (id_Sucursal, nombre, tamano, direccion, telefono, ciudad_ubicada) VALUES (secuencia_sucursales.NEXTVAL, :nombre, :tamano, :direccion, :telefono, :ciudad_ubicada)", nativeQuery = true)
        void insertSucursal(@Param("nombre") String nombre, @Param("tamano") Integer tamano,
                        @Param("direccion") String direccion, @Param("telefono") String telefono,
                        @Param("ciudad_ubicada") Integer ciudadUbicada);

        @Modifying
        @Transactional
        @Query(value = "UPDATE sucursales SET nombre = :nombre, direccion = :direccion, tamano = :tamano, telefono = :telefono, ciudad_codigo_ciudad = :ciudad_codigo_ciudad WHERE idSucursal = :idSucursal", nativeQuery = true)
        void actualizarSucursal(@Param("idSucursal") Integer idSucursal, @Param("nombre") String nombre,
                        @Param("direccion") String direccion, @Param("tamano") Integer integer,
                        @Param("telefono") String telefono,
                        @Param("ciudad_codigo_ciudad") Integer ciudadUbicada);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM sucursales WHERE idSucursal = :idSucursal", nativeQuery = true)
        void eliminarSucursal(@Param("idSucursal") int idSucursal);


        @Query(value = "SELECT S.*\r\n" + //
                        "FROM Sucursales S\r\n" + //
                        "INNER JOIN Bodegas B ON S.ID_Sucursal = B.Sucursal_atendida\r\n" + //
                        "INNER JOIN Almacenamiento_Productos AP ON B.id_Bodega = AP.Bodega_asociada\r\n" + //
                        "INNER JOIN Productos P ON AP.Producto_asociado = P.Codigo_barras\r\n" + //
                        "WHERE (:codigoBarras IS NULL OR p.CODIGO_BARRAS = :codigoBarras) " + //
                        "AND (:nombreProducto IS NULL OR p.NOMBRE = :nombreProducto)", nativeQuery = true)
        Collection<Sucursal> mostrarSucursalesDisponibilidadProducto(@Param("codigoBarras") String codigoBarras,
                                                                        @Param("nombreProducto") String nombreProducto);


}
