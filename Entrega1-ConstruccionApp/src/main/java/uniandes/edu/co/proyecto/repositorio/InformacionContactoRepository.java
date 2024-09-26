package uniandes.edu.co.proyecto.repositorio;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import uniandes.edu.co.proyecto.modelo.InformacionContacto;
import uniandes.edu.co.proyecto.modelo.InformacionContactoPK;

public interface InformacionContactoRepository extends JpaRepository<InformacionContacto, InformacionContactoPK> {

        @Query(value = "SELECT * FROM contacto_proveedores", nativeQuery = true)
        Collection<InformacionContacto> darInformacionContacto();

        @Query(value = "SELECT * FROM contacto_proveedores WHERE prov_NIT= :prov_NIT", nativeQuery = true)
        InformacionContacto darInformacionContacto(@Param("prov_NIT") int prov_NIT);

        @Modifying
        @Transactional
        @Query(value = "INSERT INTO contacto_proveedores (prov_NIT, telefono_contacto, nombre_contacto, apellido_contacto) VALUES (secuencia_contacto_proveedores.NEXTVAL, :telefono_contacto, :nombre_contacto, :apellido_contacto)", nativeQuery = true)
        void insertInformacionContacto(@Param("telefono_contacto") String telefono_contacto,
                        @Param("nombre_contacto") String nombre_contacto,
                        @Param("apellido_contacto") String apellido_contacto);

        @Modifying
        @Transactional
        @Query(value = "UPDATE contacto_proveedores SET telefono_contacto = :telefono_contacto, nombre_contacto = :nombre_contacto, apellido_contacto = :apellido_contacto WHERE prov_NIT = :prov_NIT", nativeQuery = true)
        void actualizarInformacionContacto(@Param("prov_NIT") int prov_NIT,
                        @Param("telefono_contacto") String telefono_contacto,
                        @Param("nombre_contacto") String nombre_contacto,
                        @Param("apellido_contacto") String apellido_contacto);

        @Modifying
        @Transactional
        @Query(value = "DELETE FROM contacto_proveedores WHERE prov_NIT = :prov_NIT", nativeQuery = true)
        void eliminarInformacionContacto(@Param("prov_NIT") int prov_NIT);

}
