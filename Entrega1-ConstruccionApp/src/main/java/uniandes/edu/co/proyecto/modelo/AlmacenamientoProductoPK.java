package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class AlmacenamientoProductoPK implements Serializable {

    @ManyToOne
    @JoinColumn(name = "bodega_asociada", referencedColumnName = "id_bodega")
    private Bodega bodega_asociada;

    @ManyToOne
    @JoinColumn(name = "producto_asociado", referencedColumnName = "codigo_barras")
    private Producto producto_asociado;

    public AlmacenamientoProductoPK(Bodega id_Bodega, Producto codigo_Barras) {
        super();
        this.bodega_asociada = id_Bodega;
        this.producto_asociado = codigo_Barras;
    }

    public AlmacenamientoProductoPK() {
        super();
    }

    public Bodega getBodegaAsociada() {
        return bodega_asociada;
    }

    public void setBodegaAsociada(Bodega bodega_asociada) {
        this.bodega_asociada = bodega_asociada;
    }

    public Producto getProductoAsociado() {
        return producto_asociado;
    }

    public void setProductoAsociado(Producto productoAsociado) {
        this.producto_asociado = productoAsociado;
    }

}
