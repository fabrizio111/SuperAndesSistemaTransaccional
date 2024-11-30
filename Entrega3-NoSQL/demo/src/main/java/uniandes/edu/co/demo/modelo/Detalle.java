package uniandes.edu.co.demo.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "detalles")
@ToString
public class Detalle {

    @Id
    private Producto nombreProducto;
    private float cantidadProd;
    private float precioProd;

    public Detalle(Producto nombreProducto, float cantidadProd, float precioProd) {
        this.nombreProducto = nombreProducto;
        this.cantidadProd = cantidadProd;
        this.precioProd = precioProd;
    }

    public Detalle() {
        ;
    }

    public Producto getNombreProducto() {
        return nombreProducto;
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
