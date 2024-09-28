package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "contacto_proveedores")
public class InformacionContacto {

    @EmbeddedId
    private InformacionContactoPK prov_NIT;

    private String telefonoContacto;
    private String nombreContacto;
    private String apellidoContacto;


    public InformacionContacto(Proveedor proveedor, String telefonoContacto, String nombreContacto, String apellidoContacto) {
        this.prov_NIT = new InformacionContactoPK(proveedor);
        this.telefonoContacto = telefonoContacto;
        this.nombreContacto = nombreContacto;
        this.apellidoContacto = apellidoContacto;
    }

    public InformacionContacto()
    {;}

    public InformacionContactoPK getProv_NIT() {
        return prov_NIT;
    }

    public void setProv_NIT(InformacionContactoPK prov_NIT) {
        this.prov_NIT = prov_NIT;
    }

    public String getTelefonoContacto() {
        return telefonoContacto;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        this.telefonoContacto = telefonoContacto;
    }

    public String getNombreContacto() {
        return nombreContacto;
    }

    public void setNombreContacto(String nombreContacto) {
        this.nombreContacto = nombreContacto;
    }

    public String getApellidoContacto() {
        return apellidoContacto;
    }

    public void setApellidoContacto(String apellidoContacto) {
        this.apellidoContacto = apellidoContacto;
    }

    
}

