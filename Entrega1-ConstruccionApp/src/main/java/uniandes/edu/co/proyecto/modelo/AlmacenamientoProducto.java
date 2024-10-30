package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "almacenamiento_productos")
public class AlmacenamientoProducto {

    public static final int List = 0;
    @EmbeddedId
    private AlmacenamientoProductoPK pk;
    private float costoPromProd;
    private int capacidadBodProd;
    private int puntoReOrden;

    public AlmacenamientoProducto(Bodega id_Bodega, Producto codigo_Barras, float costoPromedioProducto,
            int capacidadBodProd, int puntoReorden) {
        this.pk = new AlmacenamientoProductoPK(id_Bodega, codigo_Barras);
        this.costoPromProd = costoPromedioProducto;
        this.capacidadBodProd = capacidadBodProd;
        this.puntoReOrden = puntoReorden;
    }

    public AlmacenamientoProducto() {
        ;
    }

    public AlmacenamientoProductoPK getPk() {
        return pk;
    }

    public void setPk(AlmacenamientoProductoPK pk) {
        this.pk = pk;
    }

    public float getCostoPromedioProducto() {
        return costoPromProd;
    }

    public void setCostoPromedioProducto(float costoPromedioProducto) {
        this.costoPromProd = costoPromedioProducto;
    }

    public int getcapacidadBodProd() {
        return capacidadBodProd;
    }

    public void setcapacidadBodProd(int capacidadBodProd) {
        this.capacidadBodProd = capacidadBodProd;
    }

    public int getPuntoReorden() {
        return puntoReOrden;
    }

    public void setPuntoReorden(int puntoReorden) {
        this.puntoReOrden = puntoReorden;
    }

    public Bodega getBodega() {
        return pk.getBodegaAsociada();
    }

    public void setBodega(Bodega bodega) {
        this.pk.setBodegaAsociada(bodega);
    }

    public Producto getProducto() {
        return pk.getProductoAsociado();
    }

    public void setProducto(Producto producto) {
        this.pk.setProductoAsociado(producto);
    }

}
