package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class AlmacenamientoProductoPK implements Serializable{

    @ManyToOne
    @JoinColumn(name = "bodega_asociada", referencedColumnName = "id_bodega")
    private Bodega bodegaAsociada;

    @ManyToOne
    @JoinColumn(name = "producto_asociado", referencedColumnName = "codigo_barras")
    private Producto productoAsociado;

    public AlmacenamientoProductoPK(Bodega id_Bodega, Producto codigo_Barras) {
        super();
        this.bodegaAsociada = id_Bodega;
        this.productoAsociado = codigo_Barras;
    }

    public AlmacenamientoProductoPK(){
        super();
    }

    public Bodega getBodegaAsociada() {
        return bodegaAsociada;
    }

    public void setBodegaAsociada(Bodega bodegaAsociada) {
        this.bodegaAsociada = bodegaAsociada;
    }

    public Producto getProductoAsociado() {
        return productoAsociado;
    }

    public void setProductoAsociado(Producto productoAsociado) {
        this.productoAsociado = productoAsociado;
    }

    

}
