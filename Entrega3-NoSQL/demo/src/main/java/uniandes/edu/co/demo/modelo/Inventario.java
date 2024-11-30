package uniandes.edu.co.demo.modelo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.ToString;

@Document(collection = "inventarios")
@ToString
public class Inventario {

    @Id
    private Producto nomProducto;
    private Integer cantidadProd;
    private Integer costoPromedio;
    private Integer puntoReOrden;

    public Inventario(Producto nomProducto, Integer cantidadProd, Integer costoPromedio, Integer puntoReOrden) {

        this.nomProducto = nomProducto;
        this.cantidadProd = cantidadProd;
        this.costoPromedio = costoPromedio;
        this.puntoReOrden = puntoReOrden;
    }

    public Inventario() {
        ;
    }

    public Producto getNomProducto() {
        return nomProducto;
    }

    public void setNomProducto(Producto nomProducto) {
        this.nomProducto = nomProducto;
    }

    public float getCostoPromedio() {
        return costoPromedio;
    }

    public void setCostoPromedio(Integer costoPromedio) {
        this.costoPromedio = costoPromedio;
    }

    public Integer getPuntoReOrden() {
        return puntoReOrden;
    }

    public void setPuntoReOrden(Integer puntoReOrden) {
        this.puntoReOrden = puntoReOrden;
    }

    public float getCantidadProd() {
        return cantidadProd;
    }

    public void setCantidadProd(Integer cantidadProd) {
        this.cantidadProd = cantidadProd;
    }

}
