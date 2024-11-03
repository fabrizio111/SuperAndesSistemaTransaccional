package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "compras")

public class Compra {

    @EmbeddedId
    private CompraPK compraPK;
    @Column(name= "cantidad_prod")
    private float cantidadProd;
    @Column(name = "precio_prod")
    private float precioProd;

    // @ManyToOne
    // @JoinColumn(name = "orden_compra_asociada", referencedColumnName =
    // "id_orden_compra")
    // private OrdenCompra ordenCompra;

    // productos fk
    @Column(name="productos_id", insertable = false, updatable = false)
    private String producto_fk;
    
    public Compra(Producto producto, OrdenCompra ordenCompra, float cantidadProd, float precioProd) {
        this.compraPK = new CompraPK(producto, ordenCompra);
        this.cantidadProd = cantidadProd;
        this.precioProd = precioProd;
    }
    
    public Compra() {
        ;
    }
    

    public String getProducto_fk() {
        return producto_fk;
    }

    public Producto getProducto() {
        return compraPK.getProducto();
    }

    public CompraPK getCompraPK() {
        return compraPK;
    }

    public void setCompraPK(CompraPK compraPK) {
        this.compraPK = compraPK;
    }

    public float getCantidadProd() {
        return cantidadProd;
    }

    public void setCantidadProd(float cantidadProd) {
        this.cantidadProd = cantidadProd;
    }

    public float getPrecioProd() {
        return precioProd;
    }

    public void setPrecioProd(float precioProd) {
        this.precioProd = precioProd;
    }

}
