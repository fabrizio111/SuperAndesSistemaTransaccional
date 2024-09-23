package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.Producto;

public interface ProductoRepository extends JpaRepository<Producto, String> {

        @Query(value = "SELECT * FROM productos", nativeQuery = true)
        Collection<Producto> darProductos();

        @Query(value = "SELECT * FROM productos WHERE codigoBarras= :codigoBarras", nativeQuery = true)
        Producto darProducto(@Param("codigoBarras") String codigoBarras);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO productos (codigoBarras, nombre, costoBodega, precioUnitario, presentacion, especificacionEmpaque, espacioOcupado, pesoOcupado, fechaExpiracion, categoria) VALUES (:codigoBarras, :nombre, :costoBodega, :precioUnitario, :presentacion, :especificacionEmpaque, :espacioOcupado, :pesoOcupado, :fechaExpiracion, :categoria)", nativeQuery = true)
        void insertProducto(@Param("codigoBarras") String codigoBarras, @Param("nombre") String nombre,
                        @Param("costoBodega") float costoBodega, @Param("precioUnitario") float precioUnitario,
                        @Param("presentacion") String presentacion,
                        @Param("especificacionEmpaque") String especificacionEmpaque,
                        @Param("espacioOcupado") String espacioOcupado, @Param("pesoOcupado") String pesoOcupado,
                        @Param("fechaExpiracion") String fechaExpiracion, @Param("categoria") String categoria);

        @Modifying
        @Transactional
        @Query(value = "UPDATE productos SET nombre = :nombre, costoBodega = :costoBodega, precioUnitario = :precioUnitario, presentacion = :presentacion, especificacionEmpaque = :especificacionEmpaque, espacioOcupado = :espacioOcupado, pesoOcupado = :pesoOcupado, fechaExpiracion = :fechaExpiracion, categoria = :categoria WHERE codigoBarras = :codigoBarras", nativeQuery = true)
        void actualizarProducto(@Param("codigoBarras") String codigoBarras, @Param("nombre") String nombre,
                        @Param("costoBodega") float costoBodega, @Param("precioUnitario") float precioUnitario,
                        @Param("presentacion") String presentacion,
                        @Param("especificacionEmpaque") String especificacionEmpaque,
                        @Param("espacioOcupado") String espacioOcupado, @Param("pesoOcupado") String pesoOcupado,
                        @Param("fechaExpiracion") String fechaExpiracion, @Param("categoria") String categoria);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM productos WHERE codigoBarras = :codigoBarras", nativeQuery = true)
        void eliminarProducto(@Param("codigoBarras") String codigoBarras);

}
