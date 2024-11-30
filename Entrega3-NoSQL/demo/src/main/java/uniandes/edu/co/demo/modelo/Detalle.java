package uniandes.edu.co.demo.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "detalles")
@ToString
public class Detalle {

    @Id
    private Producto nombreProducto;
    private Integer cantidadProd;
    private Integer precioProd;

    public Detalle(Producto nombreProducto, Integer cantidadProd, Integer precioProd) {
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

    public void setCantidadProd(Integer cantidadProd) {
        this.cantidadProd = cantidadProd;
    }

    public float getPrecioProd() {
        return precioProd;
    }

    public void setPrecioProd(Integer precioProd) {
        this.precioProd = precioProd;
    }

}
