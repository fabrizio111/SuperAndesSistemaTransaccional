package uniandes.edu.co.proyecto.modelo;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "almacenamiento_productos")
public class AlmacenamientoProducto {

    @EmbeddedId
    private AlmacenamientoProductoPK pk;
    private float costoPromedioProducto;
    private int capacidadBodegaProducto;
    private int puntoReorden;

    public AlmacenamientoProducto(Bodega id_Bodega, Producto codigo_Barras, float costoPromedioProducto,
            int capacidadBodegaProducto, int puntoReorden) {
        this.pk = new AlmacenamientoProductoPK(id_Bodega, codigo_Barras);
        this.costoPromedioProducto = costoPromedioProducto;
        this.capacidadBodegaProducto = capacidadBodegaProducto;
        this.puntoReorden = puntoReorden;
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
        return costoPromedioProducto;
    }

    public void setCostoPromedioProducto(float costoPromedioProducto) {
        this.costoPromedioProducto = costoPromedioProducto;
    }

    public int getCapacidadBodegaProducto() {
        return capacidadBodegaProducto;
    }

    public void setCapacidadBodegaProducto(int capacidadBodegaProducto) {
        this.capacidadBodegaProducto = capacidadBodegaProducto;
    }

    public int getPuntoReorden() {
        return puntoReorden;
    }

    public void setPuntoReorden(int puntoReorden) {
        this.puntoReorden = puntoReorden;
    }

    public Bodega getBodega() {
        return pk.getId_Bodega();
    }

    public void setBodega(Bodega bodega) {
        this.pk.setId_Bodega(bodega);
    }

    public Producto getProducto() {
        return pk.getCodigo_Barras();
    }

    public void setProducto(Producto producto) {
        this.pk.setCodigo_Barras(producto);
    }

}
