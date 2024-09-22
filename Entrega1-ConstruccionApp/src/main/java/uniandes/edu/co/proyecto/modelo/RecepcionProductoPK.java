package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;


@Embeddable
public class RecepcionProductoPK implements Serializable{
    @ManyToOne
    @JoinColumn(name = "id_Bodega", referencedColumnName = "idBodega")
    private Bodega id_Bodega;

    @OneToOne
    @JoinColumn(name = "id_orden_compra", referencedColumnName = "id_orden_compra")
    private OrdenCompra id_orden_compra;

    public RecepcionProductoPK(Bodega id_Bodega, OrdenCompra id_orden_compra) {
        super();
        this.id_Bodega = id_Bodega;
        this.id_orden_compra = id_orden_compra;
    }

    public Bodega getId_Bodega() {
        return id_Bodega;
    }

    public void setId_Bodega(Bodega id_Bodega) {
        this.id_Bodega = id_Bodega;
    }

    public OrdenCompra getId_orden_compra() {
        return id_orden_compra;
    }

    public void setId_orden_compra(OrdenCompra id_orden_compra) {
        this.id_orden_compra = id_orden_compra;
    }

    
}
