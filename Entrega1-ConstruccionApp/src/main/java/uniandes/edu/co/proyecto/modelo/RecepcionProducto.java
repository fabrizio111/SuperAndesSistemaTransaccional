package uniandes.edu.co.proyecto.modelo;

import java.util.Date;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "recepciones_productos")

public class RecepcionProducto {

    @EmbeddedId
    private RecepcionProductoPK recepcionProductoPK;

    private Date fecha;

    public RecepcionProducto(Bodega bodegaAsociada, OrdenCompra ordenCompraAsociada, Date fecha) {
        this.recepcionProductoPK = new RecepcionProductoPK(bodegaAsociada, ordenCompraAsociada);
        this.fecha = fecha;
    }

    public RecepcionProducto() {
        ;
    }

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

}
