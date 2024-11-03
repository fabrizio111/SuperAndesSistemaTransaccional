package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class ContratacionProveedoresPK implements Serializable {

    @ManyToOne
    @JoinColumn(name = "proveedor", referencedColumnName = "NIT")
    private Proveedor proveedor;

    @ManyToOne
    @JoinColumn(name = "sucursalAsociada", referencedColumnName = "id_sucursal")
    private Sucursal sucursalAsociada;

    public ContratacionProveedoresPK() {
        super();
    }

    public ContratacionProveedoresPK(Proveedor proveedor, Sucursal sucursalAsociada) {
        super();
        this.proveedor = proveedor;
        this.sucursalAsociada = sucursalAsociada;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public Sucursal getSucursalAsociada() {
        return sucursalAsociada;
    }

    public void setSucursalAsociada(Sucursal sucursalAsociada) {
        this.sucursalAsociada = sucursalAsociada;
    }

}