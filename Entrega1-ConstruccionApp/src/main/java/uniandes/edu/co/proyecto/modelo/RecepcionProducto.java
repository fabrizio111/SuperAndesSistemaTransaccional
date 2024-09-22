package uniandes.edu.co.proyecto.modelo;

import java.util.Date;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "recepciones_productos")

public class RecepcionProducto {

    @EmbeddedId
    private RecepcionProductoPK recepcionProductoPK;

    private Date fecha;
    @ManyToOne
    @JoinColumn(name = "bodegaAsociada", referencedColumnName = "idBodega")
    private Bodega bodegaAsociada;

    @OneToOne
    @JoinColumn(name = "ordenCompraAsociada", referencedColumnName = "id_orden_compra")
    private OrdenCompra ordenCompraAsociada;

    public RecepcionProducto(Bodega bodegaAsociada, OrdenCompra ordenCompraAsociada, Date fecha) {
        this.recepcionProductoPK = new RecepcionProductoPK(bodegaAsociada, ordenCompraAsociada);
        this.fecha = fecha;
        this.bodegaAsociada = bodegaAsociada;
        this.ordenCompraAsociada = ordenCompraAsociada;
    }

    public RecepcionProducto()
    {;}

    public RecepcionProductoPK getRecepcionProductoPK() {
        return recepcionProductoPK;
    }

    public void setRecepcionProductoPK(RecepcionProductoPK recepcionProductoPK) {
        this.recepcionProductoPK = recepcionProductoPK;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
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

