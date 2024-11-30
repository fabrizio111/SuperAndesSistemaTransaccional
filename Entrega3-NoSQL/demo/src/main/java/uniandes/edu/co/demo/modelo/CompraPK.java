package uniandes.edu.co.demo.modelo;

import java.util.Objects;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@ToString
public class CompraPK {

    private Producto productos_id;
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
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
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
