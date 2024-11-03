package uniandes.edu.co.proyecto.modelo;
import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class SuministroPK implements Serializable {
    @ManyToOne
    @JoinColumn(name = "producto_asociado", referencedColumnName = "codigo_barras")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "proveedor_asociado", referencedColumnName = "NIT")
    private Proveedor proveedor;

    public SuministroPK() {
        super();
    }

    public SuministroPK(Producto producto, Proveedor proveedor) {
        super();
        this.producto = producto;
        this.proveedor = proveedor;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

}