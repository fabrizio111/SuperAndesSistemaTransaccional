package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class CompraPK implements Serializable {

    @ManyToOne
    @JoinColumn(name = "productos_id", referencedColumnName = "codigo_barras")
    private Producto productos_id;

    @ManyToOne
    @JoinColumn(name = "orden_compra_asociada", referencedColumnName = "id_orden_compra")
    private OrdenCompra orden_compra_asociada;

    public CompraPK() {
        super();
    }

    public CompraPK(Producto productos_id, OrdenCompra orden_compra_asociada) {
        super();
        this.productos_id = productos_id;
        this.orden_compra_asociada = orden_compra_asociada;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CompraPK that = (CompraPK) o;
        return Objects.equals(productos_id, that.productos_id) &&
               Objects.equals(orden_compra_asociada, that.orden_compra_asociada);
    }

    @Override
    public int hashCode() {
        return Objects.hash(productos_id, orden_compra_asociada);
    }

    public Producto getProducto() {
        return productos_id;
    }

    public void setProducto(Producto productos_id) {
        this.productos_id = productos_id;
    }

    public OrdenCompra getOrdenCompra() {
        return orden_compra_asociada;
    }

    public void setOrdenCompra(OrdenCompra orden_compra_asociada) {
        this.orden_compra_asociada = orden_compra_asociada;
    }

}
