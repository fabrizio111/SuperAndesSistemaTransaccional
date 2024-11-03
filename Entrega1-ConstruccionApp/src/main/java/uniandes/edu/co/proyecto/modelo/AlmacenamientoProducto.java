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
    private float costo_prom_prod;
    private int capacidad_bod_prod;
    private int punto_re_orden;

    public AlmacenamientoProducto(Bodega bodega_asociada, Producto producto_asociado, float costo_prom_prod,
            int capacidad_bod_prod, int punto_re_orden) {
        super();
        this.pk = new AlmacenamientoProductoPK(bodega_asociada, producto_asociado);
        this.costo_prom_prod = costo_prom_prod;
        this.capacidad_bod_prod = capacidad_bod_prod;
        this.punto_re_orden = punto_re_orden;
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
        return costo_prom_prod;
    }

    public void setCostoPromedioProducto(float costoPromedioProducto) {
        this.costo_prom_prod = costoPromedioProducto;
    }

    public int getcapacidadBodProd() {
        return capacidad_bod_prod;
    }

    public void setcapacidadBodProd(int capacidadBodProd) {
        this.capacidad_bod_prod = capacidadBodProd;
    }

    public int getPuntoReorden() {
        return punto_re_orden;
    }

    public void setPuntoReorden(int puntoReorden) {
        this.punto_re_orden = puntoReorden;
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
