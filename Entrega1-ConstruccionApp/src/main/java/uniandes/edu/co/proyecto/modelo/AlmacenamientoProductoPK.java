package uniandes.edu.co.proyecto.modelo;

import java.io.Serializable;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Embeddable
public class AlmacenamientoProductoPK implements Serializable{

    @ManyToOne
    @JoinColumn(name = "id_Bodega", referencedColumnName = "idBodega")
    private Bodega id_Bodega;

    @ManyToOne
    @JoinColumn(name = "codigo_Barras", referencedColumnName = "codigoBarras")
    private Producto codigo_Barras;

    public AlmacenamientoProductoPK(Bodega id_Bodega, Producto codigo_Barras) {
        super();
        this.id_Bodega = id_Bodega;
        this.codigo_Barras = codigo_Barras;
    }

    public Bodega getId_Bodega() {
        return id_Bodega;
    }

    public void setId_Bodega(Bodega id_Bodega) {
        this.id_Bodega = id_Bodega;
    }

    public Producto getCodigo_Barras() {
        return codigo_Barras;
    }

    public void setCodigo_Barras(Producto codigo_Barras) {
        this.codigo_Barras = codigo_Barras;
    }

}
