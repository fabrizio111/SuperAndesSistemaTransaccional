package uniandes.edu.co.demo.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "compras")
@ToString
public class Compra {

    @Id
    private CompraPK compraPK;
    private float cantidadProd;
    private float precioProd;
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
