package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class InformacionContactoPK implements Serializable {
    @ManyToOne
    @JoinColumn(name = "prov_NIT", referencedColumnName = "NIT")
    private Proveedor prov_NIT;

    public InformacionContactoPK() {
        super();
    }

    public InformacionContactoPK(Proveedor proveedor) {
        super();
        this.prov_NIT = proveedor;
    }

    public Proveedor getProv_NIT() {
        return prov_NIT;
    }

    public void setProv_NIT(Proveedor prov_NIT) {
        this.prov_NIT = prov_NIT;
    }

}
