package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "contacto_proveedores")
public class InformacionContacto {

    @EmbeddedId
    private InformacionContactoPK prov_NIT;
    private String telefono_contacto;
    private String nombre_contacto;
    private String apellido_contacto;

    public InformacionContacto(Proveedor proveedor, String telefono_contacto, String nombre_contacto, String apellido_contacto) {
        this.prov_NIT = new InformacionContactoPK(proveedor);
        this.telefono_contacto = telefono_contacto;
        this.nombre_contacto = nombre_contacto;
        this.apellido_contacto = apellido_contacto;
    }

    public InformacionContacto()
    {;}

    public InformacionContactoPK getProv_NIT() {
        return prov_NIT;
    }

    public void setProv_NIT(InformacionContactoPK prov_NIT) {
        this.prov_NIT = prov_NIT;
    }

    public String getTelefono_contacto() {
        return telefono_contacto;
    }

    public void setTelefono_contacto(String telefono_contacto) {
        this.telefono_contacto = telefono_contacto;
    }

    public String getNombre_contacto() {
        return nombre_contacto;
    }

    public void setNombre_contacto(String nombre_contacto) {
        this.nombre_contacto = nombre_contacto;
    }

    public String getApellido_contacto() {
        return apellido_contacto;
    }

    public void setApellido_contacto(String apellido_contacto) {
        this.apellido_contacto = apellido_contacto;
    }

    
}

