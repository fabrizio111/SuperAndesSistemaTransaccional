package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class CompraPK implements Serializable {

    @ManyToOne
    @JoinColumn(name = "productos_id", referencedColumnName = "codigo_barras")
    private Producto producto;

    @ManyToOne
    @JoinColumn(name = "orden_compra_asociada", referencedColumnName = "id_orden_compra")
    private OrdenCompra ordenCompra;

    public CompraPK() {
        super();
    }

    public CompraPK(Producto producto, OrdenCompra ordenCompra) {
        super();
        this.producto = producto;
        this.ordenCompra = ordenCompra;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public OrdenCompra getOrdenCompra() {
        return ordenCompra;
    }

    public void setOrdenCompra(OrdenCompra ordenCompra) {
        this.ordenCompra = ordenCompra;
    }

}
