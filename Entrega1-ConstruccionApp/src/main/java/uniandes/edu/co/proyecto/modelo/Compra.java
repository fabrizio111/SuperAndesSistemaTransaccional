package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "compras")

public class Compra {

    @EmbeddedId
    private CompraPK compraPK;
    private float cantidadProd;
    private float precioProd;

    @ManyToOne
    private OrdenCompra ordenCompra;

    public Compra(Producto producto, OrdenCompra ordenCompra, float cantidadProd, float precioProd) {
        this.compraPK = new CompraPK(producto, ordenCompra);
        this.cantidadProd = cantidadProd;
        this.precioProd = precioProd;
    }

    public Compra() {
        ;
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
