package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;


@Embeddable
public class RecepcionProductoPK implements Serializable{
    @ManyToOne
    @JoinColumn(name = "bodega_asociada", referencedColumnName = "id_bodega")
    private Bodega bodegaAsociada;

    @OneToOne
    @JoinColumn(name = "orden_compra_asociada", referencedColumnName = "id_orden_compra")
    private OrdenCompra ordenCompraAsociada;

    public RecepcionProductoPK(Bodega bodegaAsociada, OrdenCompra ordenCompraAsociada) {
        super();
        this.bodegaAsociada = bodegaAsociada;
        this.ordenCompraAsociada = ordenCompraAsociada;
    }

    public RecepcionProductoPK(){
        super();
    }

    public Bodega getBodegaAsociada() {
        return bodegaAsociada;
    }

    public void setBodegaAsociada(Bodega bodegaAsociada) {
        this.bodegaAsociada = bodegaAsociada;
    }

    public OrdenCompra getOrdenCompraAsociada() {
        return ordenCompraAsociada;
    }

    public void setOrdenCompraAsociada(OrdenCompra ordenCompraAsociada) {
        this.ordenCompraAsociada = ordenCompraAsociada;
    }


}
